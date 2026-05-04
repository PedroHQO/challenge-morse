package br.com.pedrohqo.morsejutso.service;

import br.com.pedrohqo.morsejutso.domain.JutsuSign;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import java.util.Queue;

public class JutsuPlayserService {

    public void play(Queue<JutsuSign> filaDeJutsus) throws  InterruptedException{
        System.out.println("\nExecutando Jutsu (Ative o som do PC)...");

        while(!filaDeJutsus.isEmpty()){
            JutsuSign sign = filaDeJutsus.poll();
            System.out.print(sign.getVisualRepresentation() + " ");

            if(sign == JutsuSign.SPACE){
                Thread.sleep(300);
            }else{
                generateBeep(sign.getDurationMs());
            }

            Thread.sleep(100);
        }
        System.out.println("\nJutsu Concluído!");
    }

    private void generateBeep(int durationMS){
        try{
            float sampleRate = 8000f;
            double frequency = 600.0;
            byte[] buf = new byte[1];

            AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
            SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
            sdl.open(af);
            sdl.start();

            for (int i = 0; i < durationMS * 8; i++) {
                double angle = i / (sampleRate / frequency) * 2.0 * Math.PI;
                buf[0] = (byte) (Math.sin(angle) * 127.0);
                sdl.write(buf, 0, 1);
            }

            sdl.drain();
            sdl.stop();
            sdl.close();
        } catch (Exception e) {
            System.out.println("Erro ao gerar audio: " + e.getMessage());
        }
    }
}
