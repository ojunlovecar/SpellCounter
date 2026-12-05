/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spellcount;

import static com.mycompany.spellcount.SpellCount.*;
import java.util.Map;

/**
 *
 * @author okjun
 */
public class SpellCountMain {
    public static void main(String[] args) {
        try
        {
            String text = readText(args);
            Map<String, Map<Integer, Integer>> result = countByCategory(text);
            printResult(result);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        
    }
}
