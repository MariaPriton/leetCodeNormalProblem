import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexPattern {
    public static void main(String[] args) {
        String input = "Order123 USD200 EUR300 ISO";

        // Digits Single
        Pattern p1 = Pattern.compile("\\d");
        Matcher m1 = p1.matcher(input);
        while (m1.find()) {
            System.out.println("Digits: " + m1.group()+" Index At: "+m1.start());
        }

        // Digits group
        Pattern p11 = Pattern.compile("\\d+");
        Matcher m11 = p11.matcher(input);
        while (m11.find()) {
            System.out.println("Digits: " + m11.group()+" Index At: "+m11.start());
        }
        Pattern p12 = Pattern.compile("order\\d+",Pattern.CASE_INSENSITIVE);
        Matcher m12 = p12.matcher(input);
        while (m12.find()) {
            System.out.println("Digits With Text: " + m12.group()+" Index At: "+m12.start());
        }

        // Non-digits
        Pattern p2 = Pattern.compile("\\D+");
        Matcher m2 = p2.matcher(input);
        while (m2.find()) {
            System.out.println("Non-digits: " + m2.group());
        }

        // Word boundaries
        Pattern p3 = Pattern.compile("\\bUSD\\b");
        Matcher m3 = p3.matcher(input);
        System.out.println("Contains USD? " + m3.find());

        Pattern p9 = Pattern.compile("\\bISO\\b");
        Matcher m9 = p9.matcher(input);
        System.out.println("Contains ISO? " + m9.find());

        Pattern p31 = Pattern.compile("ORDER\\b",Pattern.CASE_INSENSITIVE);
        Matcher m31 = p31.matcher(input);
        System.out.println("Contains Order? " + m31.find());

        Pattern p32 = Pattern.compile("ORDER123\\b",Pattern.CASE_INSENSITIVE);
        Matcher m32 = p32.matcher(input);
        System.out.println("Contains Order? " + m32.find());



        // Lookbehind
        Pattern p4 = Pattern.compile("(?<=USD)\\d+");
        Matcher m4 = p4.matcher(input);
        while (m4.find()) {
            System.out.println("USD Amount: " + m4.group());
        }


        // 🔢 Character Classes
        System.out.println("Character Classes:");
        System.out.println("abc123 -> .*\\d.* : " + "abc123".matches(".*\\d.*")); // true (contains digit)
        System.out.println("abc -> .*\\D.* : " + "abc".matches(".*\\D.*"));       // true (contains non-digit)
        System.out.println("hello_123 -> \\w+ : " + "hello_123".matches("\\w+")); // true (letters, digits, underscore)
        System.out.println("@ -> \\W : " + "@".matches("\\W"));                   // true (non-word char)
        System.out.println("space -> \\s : " + " ".matches("\\s"));               // true (whitespace)
        System.out.println("A -> \\S : " + "A".matches("\\S"));                   // true (non-whitespace)
        System.out.println("a -> . : " + "a".matches("."));                       // true (any single char)

        // 🔄 Quantifiers
        System.out.println("\nQuantifiers:");
        System.out.println("aaa -> a* : " + "aaa".matches("a*"));                 // true (0 or more 'a')
        System.out.println("aaa -> a+ : " + "aaa".matches("a+"));                 // true (1 or more 'a')
        System.out.println("a -> a? : " + "a".matches("a?"));                     // true (0 or 1 'a')
        System.out.println("aaa -> a{3} : " + "aaa".matches("a{3}"));             // true (exactly 3 'a')
        System.out.println("aaaa -> a{2,} : " + "aaaa".matches("a{2,}"));         // true (at least 2 'a')
        System.out.println("aaa -> a{2,4} : " + "aaa".matches("a{2,4}"));         // true (between 2 and 4 'a')

        // 🎯 Anchors & Boundaries
        System.out.println("\nAnchors & Boundaries:");
        System.out.println("abc -> ^a.* : " + "abc".matches("^a.*"));             // true (starts with 'a')
        System.out.println("abc -> .*c$ : " + "abc".matches(".*c$"));             // true (ends with 'c')
        System.out.println("cat -> \\bcat\\b : " + "cat".matches("\\bcat\\b"));   // true (word boundary around 'cat')
        System.out.println("scatter -> sca\\B.* : " + "scatter".matches("sca\\B.*")); // true (non-boundary after 'sca')

        // 🔀 Groups & Alternation
        System.out.println("\nGroups & Alternation:");
        System.out.println("abc -> (abc) : " + "abc".matches("(abc)"));           // true (capturing group)
        System.out.println("dog -> cat|dog : " + "dog".matches("cat|dog"));       // true (alternation OR)
        System.out.println("abc -> (?:abc) : " + "abc".matches("(?:abc)"));       // true (non-capturing group)

        // 👀 Lookarounds (Advanced)
        System.out.println("\nLookarounds:");
        System.out.println("abc123 -> abc(?=123).* : " + "abc123".matches("abc(?=123).*")); // true (positive lookahead)
        System.out.println("abcXYZ -> abc(?!123).* : " + "abcXYZ".matches("abc(?!123).*")); // true (negative lookahead)

        // Lookbehind requires Matcher (not full string match)
        String input1 = "USD100";
        Pattern p8 = Pattern.compile("(?<=USD)\\d+"); // positive lookbehind
        Matcher m8 = p8.matcher(input1);
        if (m8.find()) {
            System.out.println("USD100 -> (?<=USD)\\d+ : " + m8.group()); // 100
        }

        String input2 = "EUR200";
        Pattern p7 = Pattern.compile("(?<!USD)\\d+"); // negative lookbehind
        Matcher m7 = p7.matcher(input2);
        if (m7.find()) {
            System.out.println("EUR200 -> (?<!USD)\\d+ : " + m7.group()); // 200
        }

    }
}



