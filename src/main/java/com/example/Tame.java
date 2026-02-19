/*
* File: Tame.java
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

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.time.LocalDate;

public class Tame {
    public static void writeFile(String treasure) {
        try {
            tryWriteFile(treasure);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void tryWriteFile(String treasure) throws IOException {
        FileWriter fileWriter = new FileWriter(
            "adat.txt",
            Charset.forName("utf-8"),
            true
        );

        fileWriter.write(treasure + ":");
        LocalDate now = LocalDate.now();
        fileWriter.write(now.toString() + "\n");
        fileWriter.close();
    }
}
