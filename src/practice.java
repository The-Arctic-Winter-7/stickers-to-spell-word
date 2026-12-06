
import java.util.*;

public class practice {

    public static void main(String[] args) {
        String[] stickers = {
            "a".repeat(200),
            "a".repeat(100),
            "a".repeat(50),
            "a".repeat(10),
            "a"
        };
        long lastTime = System.nanoTime();
        System.out.println(stickerCount("a".repeat(200), stickers));
        System.out.println("Process finished in " + ((System.nanoTime() - lastTime) / 1000000.0) + " milliseconds.");
    }

    public static int stickerCount(String target, String[] stickerSets) {
        if (stickerSets.length == 0) {
            throw new IllegalArgumentException("You must provide at least one sticker set.");
        }
        List<HashMap<Character, Integer>> stickerFrequency = new ArrayList<>();
        for (String stickerSet : stickerSets) {
            String sticker = stickerSet.trim().toLowerCase().replace(" ", "");
            if (sticker.equals("")) {
                continue;
            }
            HashMap<Character, Integer> frequencies = new HashMap<>();
            for (char letter : sticker.toCharArray()) {
                frequencies.put(letter, frequencies.getOrDefault(letter, 0) + 1);
            }
            stickerFrequency.add(frequencies);
        }
        if (stickerFrequency.isEmpty()) {
            throw new IllegalArgumentException("You must provide at least one sticker set that is not empty.");
        }
        return stickerCount(target.trim().toLowerCase().replace(" ", ""), new HashMap<>(), stickerFrequency);
    }

    private static int stickerCount(String target, HashMap<String, Integer> memo, List<HashMap<Character, Integer>> stickerFrequency) {
        if (target.equals("")) {
            return 0;
        }
        if (memo.containsKey(target)) {
            return memo.get(target);
        }
        int min = Integer.MAX_VALUE;
        char[] letters = target.toCharArray();
        for (HashMap<Character, Integer> frequencies : stickerFrequency) {
            HashMap<Character, Integer> stickerBranchFrequency = new HashMap<>(frequencies);
            StringBuilder newTargetArray = new StringBuilder();
            for (char letter : letters) {
                int frequency = stickerBranchFrequency.getOrDefault(letter, 0);
                if (frequency == 0) {
                    newTargetArray.append(letter);
                } else {
                    stickerBranchFrequency.put(letter, frequency - 1);
                }
            }
            String newTarget = newTargetArray.toString();
            if (newTarget.length() >= target.length()) {
                continue;
            }
            int remainder = stickerCount(newTarget, memo, stickerFrequency);
            if (remainder == -1) {
                continue;
            }
            min = Math.min(min, 1 + remainder);
            if (min == 1) {
                break;
            }
        }
        int result = min == Integer.MAX_VALUE ? -1 : min;
        memo.put(target, result);
        return result;
    }

    public static int stickerCountOLD(String target, String[] stickerSets) {
        String[] fixedSet = new String[stickerSets.length];
        for (int i = 0; i < stickerSets.length; i++) {
            fixedSet[i] = stickerSets[i].trim().toLowerCase();
        }
        return stickerCountOLD(target.trim().toLowerCase(), fixedSet, new HashMap<>());
    }

    private static int stickerCountOLD(String target, String[] stickerSets, HashMap<String, Integer> memo) {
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
            int remainder = stickerCountOLD(newTarget, stickerSets, memo);
            if (remainder == -1) {
                continue;
            }
            min = Math.min(min, 1 + remainder);
        }
        int result = min == Integer.MAX_VALUE ? -1 : min;
        memo.put(target, result);
        return result;
    }
}
