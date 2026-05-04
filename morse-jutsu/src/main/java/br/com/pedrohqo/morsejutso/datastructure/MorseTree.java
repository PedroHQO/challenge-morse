package br.com.pedrohqo.morsejutso.datastructure;

public class MorseTree {
    private MorseNode root;

    public MorseTree(){
        this.root = new MorseNode(' ');
    }

    public void insert(char letter, String morceCode){
        MorseNode current = root;

        for(char symbol : morceCode.toCharArray()){
            if(symbol == '.'){
                if(current.getLeft() == null){
                    current.setLeft(new MorseNode(' '));
                }
                current = current.getLeft();
            }else if(symbol == '-'){
                if(current.getRight() == null){
                    current.setRight(new MorseNode(' '));
                }
                current = current.getRight();
            }
        }

        current.setLetter(letter);
    }

    public MorseNode getRoot(){
        return  root;
    }
}
