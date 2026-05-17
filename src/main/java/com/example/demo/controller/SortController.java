/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class SortController {

    @PostMapping("/bubble")
    public List<int[]> bubble(@RequestBody int[] arr) {

        List<int[]> steps = new ArrayList<>();
        int[] a = arr.clone();

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - i - 1; j++) {

                steps.add(a.clone());

                if (a[j] > a[j + 1]) {

                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;

                    steps.add(a.clone());
                }
            }
        }

        return steps;
    }

    @PostMapping("/selection")
    public List<int[]> selection(@RequestBody int[] arr) {

        List<int[]> steps = new ArrayList<>();
        int[] a = arr.clone();

        for (int i = 0; i < a.length - 1; i++) {

            int min = i;

            for (int j = i + 1; j < a.length; j++) {

                steps.add(a.clone());

                if (a[j] < a[min]) {
                    min = j;
                }
            }

            int t = a[min];
            a[min] = a[i];
            a[i] = t;

            steps.add(a.clone());
        }

        return steps;
    }

    @PostMapping("/insertion")
    public List<int[]> insertion(@RequestBody int[] arr) {

        List<int[]> steps = new ArrayList<>();
        int[] a = arr.clone();

        for (int i = 1; i < a.length; i++) {

            int key = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > key) {

                steps.add(a.clone());

                a[j + 1] = a[j];
                j--;

                steps.add(a.clone());
            }

            a[j + 1] = key;

            steps.add(a.clone());
        }

        return steps;
    }
}