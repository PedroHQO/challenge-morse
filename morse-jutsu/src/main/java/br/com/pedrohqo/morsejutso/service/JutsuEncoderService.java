package br.com.pedrohqo.morsejutso.service;

import br.com.pedrohqo.morsejutso.datastructure.MorseDictionary;
import br.com.pedrohqo.morsejutso.domain.JutsuSign;

import java.util.LinkedList;
import java.util.Queue;

public class JutsuEncoderService {
    public Queue<JutsuSign> encode (String text){

        Queue<JutsuSign> signQueue = new LinkedList<>();

        text = text.toUpperCase();

        for(char letter : text.toCharArray()){
            String morseCode = MorseDictionary.ALPHABET.getOrDefault(letter, " ");

            for (char symbol : morseCode.toCharArray()){
                if(symbol == '.'){
                    signQueue.add(JutsuSign.DOT);
                }else if(symbol == '-'){
                    signQueue.add(JutsuSign.DASH);
                }else{
                    signQueue.add(JutsuSign.SPACE);
                }
            }
            signQueue.add(JutsuSign.SPACE);
        }

        return signQueue;
    }
}
