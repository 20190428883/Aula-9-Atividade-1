public class AdmCodigo {
    public static void main(String[] args) {
        PilhasPalavras inversor = new PilhasPalavras();

        System.out.println();

        String fraseExemplo = "ESTE EXERCICIO E MUITO FACIL";
        String fraseInvertidaExemplo = inversor.inverter(fraseExemplo);
        System.out.println("Frase original 0 do Exemplo: " + fraseExemplo);
        System.out.println("Frase invertida do Exemplo: " + fraseInvertidaExemplo);
        System.out.println();

        String frase1 = "UM CIENTISTA DA COMPUTAÇAO E UM TECNÓLOGO EM SISTEMAS PARA INTERNET DEVEM RESOLVER OS PROBLEMAS LOGICAMENTE";
        String fraseInvertida1 = inversor.inverter(frase1);
        System.out.println("Frase original 1: " + frase1);
        System.out.println("Frase invertida 1: " + fraseInvertida1);
        System.out.println();

        String frase2 = "ESARF :ATERCES ODALERAHCAB ME AICNEIC AD OAÇATUPMOC E O OGOLÓNCET ME SAMETSIS ARAP TENRETNI OD FI ONAIOG SUPMAC SOHNIRROM OÃS SO SEROHLEM SOSRUC ED OAÇATUPMOC OD ODATSE ED .SAIOG";
        String fraseInvertida2 = inversor.inverter(frase2);
        System.out.println("Frase original 2: " + frase2);
        System.out.println("Frase invertida 2: " + fraseInvertida2);
    }
}
