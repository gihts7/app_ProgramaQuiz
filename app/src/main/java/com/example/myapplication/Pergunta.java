package com.example.myapplication;

public class Pergunta {
        private String enunciado;

        private String alternativa1;
        private String alternativa2;
        private String alternativa3;
        private String alternativa4;

        private int respostaCorreta;

        public Pergunta(String enunciado, String alternativa1, String alternativa2, String alternativa3, String alternativa4, int respostaCorreta) {

            this.enunciado = enunciado;
            this.alternativa1 = alternativa1;
            this.alternativa2 = alternativa2;
            this.alternativa3 = alternativa3;
            this.alternativa4 = alternativa4;
            this.respostaCorreta = respostaCorreta;
        }

        public String getEnunciado() {
            return enunciado;
        }

        public String getAlternativa1() {
            return alternativa1;
        }

        public String getAlternativa2() {
            return alternativa2;
        }

        public String getAlternativa3() {
            return alternativa3;
        }

        public String getAlternativa4() {
            return alternativa4;
        }

        public int getRespostaCorreta() {
            return respostaCorreta;
        }

}
