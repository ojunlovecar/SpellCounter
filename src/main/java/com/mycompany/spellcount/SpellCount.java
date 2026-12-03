/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.spellcount;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class SpellCount {

    // 集計用カテゴリ(半角空白・全角空白は別々に数える)
    private static final String[] CATEGORIES = {
        "ひらがな", "カタカナ", "半角空白", "全角空白", "その他"
    };
    
    /** 引数があればそれを、なければ標準入力から文字列を取得する */
    public static String readText() {
        System.out.print("文字列を入力してください: ");
        Scanner scanner = new Scanner(System.in);
        String s=scanner.nextLine();
        if (s.length() > 0) {
            return String.join(" ", s);
        }

        // 入力が1行もない場合(EOF)でも例外にならないよう、空文字列を返す
        return scanner.hasNextLine() ? scanner.nextLine() : "";
    }

    /** カテゴリ -> (文字 -> 出現回数) の形で集計する。文字は出現順を保つ */
    public static Map<String, Map<Integer, Integer>> countByCategory(String text) {
        Map<String, Map<Integer, Integer>> result = new LinkedHashMap<>();
        for (String category : CATEGORIES) {
            result.put(category, new LinkedHashMap<>());
        }

        text.codePoints().forEach(cp ->
            result.get(categoryOf(cp)).merge(cp, 1, Integer::sum));

        return result;
    }

    /** 集計結果を表示する(出現した文字がないカテゴリは省略) */
    public static void printResult(Map<String, Map<Integer, Integer>> result) {
        printCharacters("ひらがな", result);
        printCharacters("カタカナ", result);
        printSpaces(result);
        printOther(result);
    }

    /** ひらがな・カタカナ: 見出し(合計)と、文字ごとの出現回数を表示する */
    public static void printCharacters(String category, Map<String, Map<Integer, Integer>> result) {
        Map<Integer, Integer> counts = result.get(category);
        if (counts.isEmpty()) return;

        System.out.println("【" + category + "】 合計 " + total(counts) + " 文字");
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            String ch = new String(Character.toChars(e.getKey()));
            System.out.println("  " + ch + " : " + e.getValue());
        }
    }

    /** 空白: 見出し(半角+全角の合計)と、半角・全角それぞれの文字数を表示する */
    public static void printSpaces(Map<String, Map<Integer, Integer>> result) {
        int half = total(result.get("半角空白"));
        int full = total(result.get("全角空白"));
        if (half + full == 0) return;

        System.out.println("【空白】 合計 " + (half + full) + " 文字");
        if (half > 0) System.out.println("半角空白:" + half + "文字");
        if (full > 0) System.out.println("全角空白:" + full + "文字");
    }

    /** その他(漢字・英字・長音符など): 文字ごとに分けず、合計だけを表示する */
    public static void printOther(Map<String, Map<Integer, Integer>> result) {
        int total = total(result.get("その他"));
        if (total == 0) return;

        System.out.println("【その他】\u3000合計" + total + "文字");
    }

    /** 出現回数の合計を返す */
    public static int total(Map<Integer, Integer> counts) {
        return counts.values().stream().mapToInt(Integer::intValue).sum();
    }

    /** 文字の種類を判定する */
    public static String categoryOf(int cp) {
        
        Character.UnicodeBlock block = Character.UnicodeBlock.of(cp);
        if (cp == ' ') 
        {
            return "半角空白";
        }
        else if(cp == '\u3000')
        {
                return "全角空白";
        }
        
        // 長音符(ー / 半角ｰ)はカタカナ扱いにせず「その他」にする
        if (cp == '\u30FC' || cp == '\uFF70') 
        {
            return "その他";
        }

        if (block == Character.UnicodeBlock.HIRAGANA) 
        {
            return "ひらがな";
        } 
        else if (block == Character.UnicodeBlock.KATAKANA || block == Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS || (cp >= 0xFF66 && cp <= 0xFF9F)) 
        {   // 半角カタカナ
            return "カタカナ";
        }
        else
        {
          return "その他";  
        }
    }
}
