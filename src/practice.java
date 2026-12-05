import java.util.*;

public class practice {

    public static void main(String[] args) {
        String[] stickers = {"facebook", "instagram"};
        System.out.println(stickerCount("aaaaaf", stickers));
    }

    public static int stickerCount(String target, String[] stickerSets) {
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
            int remainder = stickerCount(newTarget.toString(), stickerSets);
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
