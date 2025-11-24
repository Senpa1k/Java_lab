package org;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        PrefTrie trie = new PrefTrie();
        Scanner sc = new Scanner(System.in);
        int cmd;

        while (true) {
            try {
                System.out.println("1 Add word");
                System.out.println("2 Check word");
                System.out.println("3 Check prefix");
                System.out.println("4 Print words by prefix");
                System.out.println("5 Visualize tree");
                System.out.println("0 Exit");
                System.out.print("Enter digit: ");
                cmd = sc.nextInt();
                sc.nextLine();

                if (cmd == 0) {
                    System.exit(0);
                }

                if (cmd == 1) {
                    System.out.print("Enter a word: ");
                    String s = sc.nextLine().toLowerCase();
                    trie.insert(s);
                    System.out.println("Word added");

                } else if (cmd == 2) {
                    System.out.print("Enter a word: ");
                    String s = sc.nextLine().toLowerCase();
                    if (trie.contains(s)) {
                        System.out.println("The word exists");
                    } else {
                        System.out.println("The word does not exist");
                    }

                } else if (cmd == 3) {
                    System.out.print("Enter a prefix: ");
                    String s = sc.nextLine().toLowerCase();
                    if (trie.startsWith(s)) {
                        System.out.println("There are words with this prefix");
                    } else {
                        System.out.println("No words with this prefix");
                    }

                } else if (cmd == 4) {
                    System.out.print("Enter a prefix: ");
                    String s = sc.nextLine().toLowerCase();
                    Array<String> list = trie.getByPrefix(s);
                    System.out.println("Words found:");
                    for (int i = 0; i < list.get_size(); i++) {
                        System.out.println(list.get_by_ind(i));
                    }
                } else if (cmd == 5) {
                    System.out.println("Trie visualization:");
                    trie.visualize();
                } else {
                    System.out.println("Unknown command");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input");
                sc.nextLine(); 
            } catch (Exception e) {
                System.out.println(e.getMessage());
                sc.nextLine();
            }
        }
    }

}

