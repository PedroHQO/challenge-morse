package br.com.pedrohqo.morsejutso.service;

import java.util.Stack;

public class SecretScrollService {
    public String reverseMessage(String text){
        Stack<Character> stack = new Stack<>();

        for (char letter : text.toCharArray()){
            stack.push(letter);
        }

        StringBuilder reversedText = new StringBuilder();

        while(!stack.isEmpty()){
            reversedText.append(stack.pop());
        }
        return reversedText.toString();
    }
}
