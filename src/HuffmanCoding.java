import java.util.*;

public class HuffmanCoding {

    private Map<Character,String> codes =
            new HashMap<>();

    public Map<Character,Integer>
    calculateFrequency(String text){

        Map<Character,Integer> frequency =
                new HashMap<>();

        for(char c : text.toCharArray()){

            frequency.put(
                    c,
                    frequency.getOrDefault(c,0)+1
            );
        }

        return frequency;
    }

    public HuffmanNode buildTree(
            Map<Character,Integer> frequencyMap){

        PriorityQueue<HuffmanNode> heap =
                new PriorityQueue<>();

        for(Map.Entry<Character,Integer> entry :
                frequencyMap.entrySet()){

            heap.add(
                    new HuffmanNode(
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }

        while(heap.size()>1){

            HuffmanNode left =
                    heap.poll();

            HuffmanNode right =
                    heap.poll();

            HuffmanNode merged =
                    new HuffmanNode(
                            '\0',
                            left.frequency +
                                    right.frequency
                    );

            merged.left = left;
            merged.right = right;

            heap.add(merged);
        }

        return heap.poll();
    }

    public void generateCodes(
            HuffmanNode root,
            String code){

        if(root==null)
            return;

        if(root.left==null &&
                root.right==null){

            codes.put(
                    root.character,
                    code
            );
        }

        generateCodes(
                root.left,
                code+"0"
        );

        generateCodes(
                root.right,
                code+"1"
        );
    }

    public String compress(String text){

        StringBuilder compressed =
                new StringBuilder();

        for(char c :
                text.toCharArray()){

            compressed.append(
                    codes.get(c)
            );
        }

        return compressed.toString();
    }

    public String decompress(
            String compressedText){

        Map<String,Character> reverse =
                new HashMap<>();

        for(Map.Entry<Character,String> entry :
                codes.entrySet()){

            reverse.put(
                    entry.getValue(),
                    entry.getKey()
            );
        }

        StringBuilder result =
                new StringBuilder();

        String current = "";

        for(char bit :
                compressedText.toCharArray()){

            current += bit;

            if(reverse.containsKey(current)){

                result.append(
                        reverse.get(current)
                );

                current = "";
            }
        }

        return result.toString();
    }

    public Map<Character,String> getCodes(){
        return codes;
    }
}