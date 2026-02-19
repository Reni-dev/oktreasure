/*
* File: Treasure.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-02-15
* Github: https://github.com/oktatrefakt/
* Licenc: MIT

* Refaktored by: Hanák Renáta
* Date: 2026-02-19
* Class: Szoft2/N
*/

package com.example;

import java.util.Scanner;

public class Treasure {
    public static void getTreasure() {
        try(
            Scanner scanner = new Scanner(System.in, "UTF-8")) {
            System.out.print("Műkincs: ");
            String treasure = scanner.nextLine();

            Tame.writeFile(treasure);
        }
    }
}