import java.util.*;

public class Main {

    public static void main(String[] args)
            throws Exception {

        String text =
                FileManager.readFile(
                        "input_files/sample.txt"
                );

        HuffmanCoding hc =
                new HuffmanCoding();

        Map<Character,Integer> frequency =
                hc.calculateFrequency(text);

        System.out.println(
                "Frequency Table"
        );

        for(Map.Entry<Character,Integer> entry :
                frequency.entrySet()){

            System.out.println(
                    entry.getKey()
                            +" -> "
                            +entry.getValue()
            );
        }

        HuffmanNode root =
                hc.buildTree(frequency);

        hc.generateCodes(root,"");

        System.out.println(
                "\nHuffman Codes"
        );

        for(Map.Entry<Character,String> entry :
                hc.getCodes().entrySet()){

            System.out.println(
                    entry.getKey()
                            +" -> "
                            +entry.getValue()
            );
        }

        String compressed =
                hc.compress(text);

        FileManager.writeFile(
                "compressed_files/compressed.txt",
                compressed
        );

        String decompressed =
                hc.decompress(compressed);

        FileManager.writeFile(
                "decompressed_files/decompressed.txt",
                decompressed
        );

        System.out.println(
                "\nCompression Done"
        );
    }
}