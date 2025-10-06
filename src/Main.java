import java.util.Scanner;

public class Main {
    static int index = 0;
    static String json;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        json = scanner.nextLine().trim();
        scanner.close();

        if (json.length() == 0 || json.charAt(0) != '{') {
            System.out.println(0);
            return;
        }

        index = 0;
        int count = parseObject();
        System.out.println(count);
    }

    static int parseObject() {
        if (json.charAt(index) != '{') return 0;
        index++;

        int count = 1;

        while (index < json.length() && json.charAt(index) != '}') {
            skipWhitespace();
            if (!parseString()) return 0;
            skipWhitespace();
            if (index >= json.length() || json.charAt(index) != ':') return 0;
            index++;
            skipWhitespace();

            count += parseValue();
            skipWhitespace();

            if (index < json.length() && json.charAt(index) == ',') index++; // رد کردن `,`
        }

        if (index >= json.length() || json.charAt(index) != '}') return 0;
        index++;
        return count;
    }

    static int parseArray() {
        if (json.charAt(index) != '[') return 0;
        index++;

        int count = 1;

        while (index < json.length() && json.charAt(index) != ']') {
            skipWhitespace();
            count += parseValue();
            skipWhitespace();

            if (index < json.length() && json.charAt(index) == ',') index++; // رد کردن `,`
        }

        if (index >= json.length() || json.charAt(index) != ']') return 0;
        index++;
        return count;
    }

    static int parseValue() {
        skipWhitespace();
        if (index >= json.length()) return 0;

        char c = json.charAt(index);
        if (c == '{') return parseObject();
        if (c == '[') return parseArray();
        if (c == '"') return parseString() ? 1 : 0;
        if (Character.isDigit(c) || c == '-') return parseNumber();
        if (json.startsWith("true", index)) { index += 4; return 1; }
        if (json.startsWith("false", index)) { index += 5; return 1; }
        if (json.startsWith("null", index)) { index += 4; return 1; }

        return 0;
    }

    static boolean parseString() {
        if (json.charAt(index) != '"') return false;
        index++;

        while (index < json.length() && json.charAt(index) != '"') {
            if (json.charAt(index) == '\\') {
                index++;
                if (index >= json.length()) return false;
            }
            index++;
        }

        if (index >= json.length() || json.charAt(index) != '"') return false;
        index++;

        return true;
    }

    static int parseNumber() {
        int start = index;
        if (json.charAt(index) == '-') index++;

        while (index < json.length() && Character.isDigit(json.charAt(index))) index++;
        if (index < json.length() && json.charAt(index) == '.') {
            index++;
            while (index < json.length() && Character.isDigit(json.charAt(index))) index++;
        }

        return index > start ? 1 : 0;
    }

    static void skipWhitespace() {
        while (index < json.length() && Character.isWhitespace(json.charAt(index))) index++;
    }
}

