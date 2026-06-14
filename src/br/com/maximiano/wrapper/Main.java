package br.com.maximiano.wrapper;

public class Main {
    public static void main(String[] args) {
        // 1. Conversão IMPLÍCITA (automática)
        int numInt = 10;
        long numLong = numInt;  // int → long
        System.out.println("Implícita: int " + numInt + " → long " + numLong);

        // 2. Conversão EXPLÍCITA (cast) com perda
        int numIntGrande = 130;
        byte numByte = (byte) numIntGrande;  // int → byte (estouro)
        System.out.println("Explícita (cast): int " + numIntGrande + " → byte " + numByte);

        // 3. Primitivo → Wrapper
        int primitivo = 42;
        Integer wrapper = Integer.valueOf(primitivo);
        System.out.println("Primitivo → Wrapper: " + primitivo + " → " + wrapper);

        // 4. Wrapper → Primitivo
        Integer wrapper2 = 99;
        int primitivo2 = wrapper2.intValue();
        System.out.println("Wrapper → Primitivo: " + wrapper2 + " → " + primitivo2);

        // 5. Extra: short também pode ser convertido (explícito)
        short numShort = (short) numInt;
        System.out.println("int → short (cast): " + numInt + " → " + numShort);
    }
}