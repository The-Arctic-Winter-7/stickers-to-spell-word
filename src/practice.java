
import java.util.*;

public class practice {

    public static void main(String[] args) {
        String[] stickers = {"a", "aa", "aaa", "aaaa"};
        long lastTime = System.nanoTime();
        System.out.println(stickerCount("a".repeat(20), stickers));
        System.out.println("Process finished in " + ((System.nanoTime() - lastTime) / 1000000.0) + " milliseconds.");
    }

    public static int stickerCount(String target, String[] stickerSets) {
        String[] fixedSet = new String[stickerSets.length];
        for (int i = 0; i < stickerSets.length; i++) {
            fixedSet[i] = stickerSets[i].trim().toLowerCase();
        }
        return stickerCount(target.trim().toLowerCase(), fixedSet, new HashMap<>());
    }

    private static int stickerCount(String target, String[] stickerSets, HashMap<String, Integer> memo) {
        if (target.equals("")) {
            return 0;
        }
        if (stickerSets.length == 0 || (stickerSets.length == 1 && stickerSets[0].equals(""))) {
            throw new IllegalArgumentException("You must provide at least one sticker set.");
        }
        if (memo.containsKey(target)) {
            return memo.get(target);
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < stickerSets.length; i++) {
            HashMap<Character, Integer> stickerFrequency = new HashMap<>();
            //ArrayList<Character> targetCharacterArray = new ArrayList<>();
            StringBuilder newTargetArray = new StringBuilder();
            for (int j = 0; j < stickerSets[i].length(); j++) {
                stickerFrequency.put(stickerSets[i].charAt(j), stickerFrequency.getOrDefault(stickerSets[i].charAt(j), 0) + 1);
            }
            for (char letter : target.toLowerCase().toCharArray()) {
                if (stickerFrequency.getOrDefault(letter, 0) == 0 && letter != ' ') {
                    newTargetArray.append(letter);
                    continue;
                } else if (letter == ' ') {
                    continue;
                }
                stickerFrequency.put(letter, stickerFrequency.get(letter) - 1);
            }
            String newTarget = newTargetArray.toString();
            if (newTarget.length() >= target.length()) {
                continue;
            }
            int remainder = stickerCount(newTarget, stickerSets, memo);
            if (remainder == -1) {
                continue;
            }
            min = Math.min(min, 1 + remainder);
        }
        int result = min == Integer.MAX_VALUE ? -1 : min;
        memo.put(target, result);
        return result;
    }

    public static int stickerCountOLD(String target, String[] stickerSets) {
        if (target.trim().equals("")) {
            return 0;
        }
        if (stickerSets.length == 0 || (stickerSets.length == 1 && stickerSets[0].trim().equals(""))) {
            throw new IllegalArgumentException("You must provide at least one sticker set.");
        }
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < stickerSets.length; i++) {
            HashMap<Character, Integer> stickerFrequency = new HashMap<>();
            ArrayList<Character> targetCharacterArray = new ArrayList<>();
            stickerSets[i] = stickerSets[i].toLowerCase();
            for (int j = 0; j < stickerSets[i].length(); j++) {
                stickerFrequency.put(stickerSets[i].charAt(j), stickerFrequency.getOrDefault(stickerSets[i].charAt(j), 0) + 1);
            }
            for (char letter : target.toLowerCase().toCharArray()) {
                if (stickerFrequency.getOrDefault(letter, 0) == 0 && letter != ' ') {
                    targetCharacterArray.add(letter);
                    continue;
                } else if (letter == ' ') {
                    continue;
                }
                stickerFrequency.put(letter, stickerFrequency.get(letter) - 1);
            }
            StringBuilder newTarget = new StringBuilder(targetCharacterArray.size());
            for (Character c : targetCharacterArray) {
                newTarget.append(c);
            }
            if (newTarget.length() >= target.length()) {
                continue;
            }
            int remainder = stickerCountOLD(newTarget.toString(), stickerSets);
            if (remainder == -1) {
                continue;
            }
            result.add(1 + remainder);
        }
        if (!result.isEmpty()) {
            return Collections.min(result);
        }
        return -1;
    }
}
