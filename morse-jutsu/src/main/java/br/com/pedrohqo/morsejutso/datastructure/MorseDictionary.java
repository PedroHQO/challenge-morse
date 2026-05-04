package br.com.pedrohqo.morsejutso.datastructure;

import java.util.HashMap;
import java.util.Map;

public class MorseDictionary {

    public static final Map<Character, String> ALPHABET = new HashMap<>();

    static{
        ALPHABET.put('A', ".-");
        ALPHABET.put('B', "-...");
        ALPHABET.put('C', "-.-.");
        ALPHABET.put('D', "-..");
        ALPHABET.put('E', ".");
        ALPHABET.put('F', "..-.");
        ALPHABET.put('G', "--.");
        ALPHABET.put('H', "....");
        ALPHABET.put('I', "..");
        ALPHABET.put('J', ".---");
        ALPHABET.put('K', "-.-");
        ALPHABET.put('L', ".-..");
        ALPHABET.put('M', "--");
        ALPHABET.put('N', "-.");
        ALPHABET.put('O', "---");
        ALPHABET.put('P', ".--.");
        ALPHABET.put('Q', "--.-");
        ALPHABET.put('R', ".-.");
        ALPHABET.put('S', "...");
        ALPHABET.put('T', "-");
        ALPHABET.put('U', "..-");
        ALPHABET.put('V', "...-");
        ALPHABET.put('W', ".--");
        ALPHABET.put('X', "-..-");
        ALPHABET.put('Y', "-.--");
        ALPHABET.put('Z', "--..");
        ALPHABET.put('1', ".----");
        ALPHABET.put('2', "..---");
        ALPHABET.put('3', "...--");
        ALPHABET.put('4', "....-");
        ALPHABET.put('5', ".....");
        ALPHABET.put('6', "-....");
        ALPHABET.put('7', "--...");
        ALPHABET.put('8', "---..");
        ALPHABET.put('9', "----.");
        ALPHABET.put('0', "-----");
        ALPHABET.put(' ', " ");
    }
}
