package br.com.pedrohqo.morsejutso.domain;

public enum JutsuSign {
    DOT("Selo do Fogo \uD83D\uDD25\uFE0F", 150),
    DASH("Selo do Raio \u26A1\uFE0F", 450),
    SPACE(" ", 0);

    private final String visualRepresentation;
    private final int durationMs;

    JutsuSign(String visualRepresentation, int durationMs) {
        this.visualRepresentation = visualRepresentation;
        this.durationMs = durationMs;
    }

    public String getVisualRepresentation() {
        return visualRepresentation;
    }

    public int getDurationMs() {
        return durationMs;
    }
}
