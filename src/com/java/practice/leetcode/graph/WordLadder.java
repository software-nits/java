package com.java.practice.leetcode.graph;

import java.util.*;

public class WordLadder {
    static void main() {
        String beginWord = "hit";
        String endWord = "cog";
        String[] wordList = {"hot","dot","dog","lot","log","cog"};
        System.out.println(ladderLength(beginWord, endWord, wordList));
    }

    private static int ladderLength(String beginWord, String endWord, String[] wordList) {
        Set<String> wordSet = new HashSet<>(Arrays.asList(wordList));
        int result=0;
        if(beginWord.equals(endWord)) return result;
        Queue<List<String>> queue = new LinkedList<>();
        queue.add(List.of(beginWord));
        while(!queue.isEmpty()){
            List<String> path = queue.poll();
            result = Math.max(result,path.size());
            List<String> list = new ArrayList<>();
            for(String p:path){
                char[] word = p.toCharArray();
                char temp = ' ';
                for(int i=0;i<word.length;i++){
                    temp = word[i];
                    for(char ch = 'a';ch<='z';ch++){
                        word[i]=ch;
                        if(wordSet.contains(new String(word))){
                            list.add(new String(word));
                        }
                    }
                    word[i]=temp;
                }
            }
        }
        return 0;
    }
}
