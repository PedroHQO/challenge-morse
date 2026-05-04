package br.com.pedrohqo.morsejutso.service;

import br.com.pedrohqo.morsejutso.datastructure.MorseDictionary;
import br.com.pedrohqo.morsejutso.datastructure.MorseNode;
import br.com.pedrohqo.morsejutso.datastructure.MorseTree;

import java.util.Map;

public class JutsuDecoderService {

    private MorseTree tree;

    public JutsuDecoderService() {
        this.tree = new MorseTree();
        buildTree();
    }

    private void buildTree() {
        for (Map.Entry<Character, String> entry : MorseDictionary.ALPHABET.entrySet()){
            if(entry.getKey() != ' '){
                tree.insert(entry.getKey(), entry.getValue());
            }
        }
    }

    public String decode(String moreMessage){
        StringBuilder decodedText = new StringBuilder();
        String[] morseLetters = moreMessage.split(" ");

        for (String  morseLetter : morseLetters){
            if(morseLetter.isEmpty()) continue;

            MorseNode current = tree.getRoot();

            for(char symbol : morseLetter.toCharArray()){
                if(symbol == '.'){
                    current = current.getLeft();
                }else if(symbol == '-'){
                    current = current.getRight();
                }

                if(current == null) break;
            }

            if(current != null && current.getLetter() != ' '){
                decodedText.append(current.getLetter());
            }else{
                decodedText.append("?");
            }
        }

        return decodedText.toString();
    }
}
