package com.applovin.exoplayer2.common.base;

import java.util.Arrays;
import java.util.BitSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public abstract class CharMatcher implements Predicate<Character> {
    public abstract boolean matches(char c2);

    public static CharMatcher any() {
        return C1006b.f2527nK;
    }

    public static CharMatcher none() {
        return C1027w.f2548oe;
    }

    public static CharMatcher whitespace() {
        return C1005aa.f2526oj;
    }

    public static CharMatcher breakingWhitespace() {
        return C1009e.f2530nN;
    }

    public static CharMatcher ascii() {
        return C1008d.f2529nM;
    }

    @Deprecated
    public static CharMatcher digit() {
        return C1010f.f2531nO;
    }

    @Deprecated
    public static CharMatcher javaDigit() {
        return C1018n.f2540nW;
    }

    @Deprecated
    public static CharMatcher javaLetter() {
        return C1020p.f2542nY;
    }

    @Deprecated
    public static CharMatcher javaLetterOrDigit() {
        return C1021q.f2543nZ;
    }

    @Deprecated
    public static CharMatcher javaUpperCase() {
        return C1023s.f2545ob;
    }

    @Deprecated
    public static CharMatcher javaLowerCase() {
        return C1022r.f2544oa;
    }

    public static CharMatcher javaIsoControl() {
        return C1019o.f2541nX;
    }

    @Deprecated
    public static CharMatcher invisible() {
        return C1014j.f2535nS;
    }

    @Deprecated
    public static CharMatcher singleWidth() {
        return C1030z.f2554oh;
    }

    /* renamed from: is */
    public static CharMatcher m3603is(char c2) {
        return new C1015k(c2);
    }

    public static CharMatcher isNot(char c2) {
        return new C1017m(c2);
    }

    public static CharMatcher anyOf(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return none();
        }
        if (length == 1) {
            return m3603is(charSequence.charAt(0));
        }
        if (length == 2) {
            return isEither(charSequence.charAt(0), charSequence.charAt(1));
        }
        return new C1007c(charSequence);
    }

    public static CharMatcher noneOf(CharSequence charSequence) {
        return anyOf(charSequence).negate();
    }

    public static CharMatcher inRange(char c2, char c3) {
        return new C1013i(c2, c3);
    }

    public static CharMatcher forPredicate(Predicate<? super Character> predicate) {
        return predicate instanceof CharMatcher ? (CharMatcher) predicate : new C1012h(predicate);
    }

    protected CharMatcher() {
    }

    public CharMatcher negate() {
        return new C1025u(this);
    }

    public CharMatcher and(CharMatcher charMatcher) {
        return new C1004a(this, charMatcher);
    }

    /* renamed from: or */
    public CharMatcher mo3604or(CharMatcher charMatcher) {
        return new C1028x(this, charMatcher);
    }

    void setBits(BitSet bitSet) {
        for (int i2 = 65535; i2 >= 0; i2--) {
            if (matches((char) i2)) {
                bitSet.set(i2);
            }
        }
    }

    public boolean matchesAnyOf(CharSequence charSequence) {
        return !matchesNoneOf(charSequence);
    }

    public boolean matchesAllOf(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesNoneOf(CharSequence charSequence) {
        return indexIn(charSequence) == -1;
    }

    public int indexIn(CharSequence charSequence) {
        return indexIn(charSequence, 0);
    }

    public int indexIn(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        Preconditions.checkPositionIndex(i2, length);
        while (i2 < length) {
            if (matches(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public int lastIndexIn(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (matches(charSequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public int countIn(CharSequence charSequence) {
        int i2 = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (matches(charSequence.charAt(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public String removeFrom(CharSequence charSequence) {
        String charSequence2 = charSequence.toString();
        int indexIn = indexIn(charSequence2);
        if (indexIn == -1) {
            return charSequence2;
        }
        char[] charArray = charSequence2.toCharArray();
        int i2 = 1;
        while (true) {
            indexIn++;
            while (indexIn != charArray.length) {
                if (matches(charArray[indexIn])) {
                    break;
                }
                charArray[indexIn - i2] = charArray[indexIn];
                indexIn++;
            }
            return new String(charArray, 0, indexIn - i2);
            i2++;
        }
    }

    public String retainFrom(CharSequence charSequence) {
        return negate().removeFrom(charSequence);
    }

    public String replaceFrom(CharSequence charSequence, char c2) {
        String charSequence2 = charSequence.toString();
        int indexIn = indexIn(charSequence2);
        if (indexIn == -1) {
            return charSequence2;
        }
        char[] charArray = charSequence2.toCharArray();
        charArray[indexIn] = c2;
        while (true) {
            indexIn++;
            if (indexIn < charArray.length) {
                if (matches(charArray[indexIn])) {
                    charArray[indexIn] = c2;
                }
            } else {
                return new String(charArray);
            }
        }
    }

    public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
        int length = charSequence2.length();
        if (length == 0) {
            return removeFrom(charSequence);
        }
        int i2 = 0;
        if (length == 1) {
            return replaceFrom(charSequence, charSequence2.charAt(0));
        }
        String charSequence3 = charSequence.toString();
        int indexIn = indexIn(charSequence3);
        if (indexIn == -1) {
            return charSequence3;
        }
        int length2 = charSequence3.length();
        StringBuilder sb = new StringBuilder(((length2 * 3) / 2) + 16);
        do {
            sb.append((CharSequence) charSequence3, i2, indexIn);
            sb.append(charSequence2);
            i2 = indexIn + 1;
            indexIn = indexIn(charSequence3, i2);
        } while (indexIn != -1);
        sb.append((CharSequence) charSequence3, i2, length2);
        return sb.toString();
    }

    public String trimFrom(CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length && matches(charSequence.charAt(i2))) {
            i2++;
        }
        int i3 = length - 1;
        while (i3 > i2 && matches(charSequence.charAt(i3))) {
            i3--;
        }
        return charSequence.subSequence(i2, i3 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!matches(charSequence.charAt(i2))) {
                return charSequence.subSequence(i2, length).toString();
            }
        }
        return "";
    }

    public String trimTrailingFrom(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }

    public String collapseFrom(CharSequence charSequence, char c2) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (matches(charAt)) {
                if (charAt != c2 || (i2 != length - 1 && matches(charSequence.charAt(i2 + 1)))) {
                    StringBuilder sb = new StringBuilder(length);
                    sb.append(charSequence, 0, i2);
                    sb.append(c2);
                    return finishCollapseFrom(charSequence, i2 + 1, length, c2, sb, true);
                }
                i2++;
            }
            i2++;
        }
        return charSequence.toString();
    }

    public String trimAndCollapseFrom(CharSequence charSequence, char c2) {
        int length = charSequence.length();
        int i2 = length - 1;
        int i3 = 0;
        while (i3 < length && matches(charSequence.charAt(i3))) {
            i3++;
        }
        int i4 = i2;
        while (i4 > i3 && matches(charSequence.charAt(i4))) {
            i4--;
        }
        if (i3 == 0 && i4 == i2) {
            return collapseFrom(charSequence, c2);
        }
        int i5 = i4 + 1;
        return finishCollapseFrom(charSequence, i3, i5, c2, new StringBuilder(i5 - i3), false);
    }

    private String finishCollapseFrom(CharSequence charSequence, int i2, int i3, char c2, StringBuilder sb, boolean z) {
        while (i2 < i3) {
            char charAt = charSequence.charAt(i2);
            if (!matches(charAt)) {
                sb.append(charAt);
                z = false;
            } else if (!z) {
                sb.append(c2);
                z = true;
            }
            i2++;
        }
        return sb.toString();
    }

    @Override // com.applovin.exoplayer2.common.base.Predicate
    @Deprecated
    public boolean apply(Character ch) {
        return matches(ch.charValue());
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String showCharacter(char c2) {
        char[] cArr = {AbstractJsonLexerKt.STRING_ESC, AbstractJsonLexerKt.UNICODE_ESC, 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$g */
    static abstract class AbstractC1011g extends CharMatcher {
        AbstractC1011g() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return new C1026v(this);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$t */
    static abstract class AbstractC1024t extends AbstractC1011g {

        /* renamed from: oc */
        private final String f2546oc;

        AbstractC1024t(String str) {
            this.f2546oc = (String) Preconditions.checkNotNull(str);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public final String toString() {
            return this.f2546oc;
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$v */
    static class C1026v extends C1025u {
        C1026v(CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$b */
    private static final class C1006b extends AbstractC1024t {

        /* renamed from: nK */
        static final C1006b f2527nK = new C1006b();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return true;
        }

        private C1006b() {
            super("CharMatcher.any()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i2) {
            int length = charSequence.length();
            Preconditions.checkPositionIndex(i2, length);
            if (i2 == length) {
                return -1;
            }
            return i2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            return charSequence.length() - 1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c2) {
            char[] cArr = new char[charSequence.length()];
            Arrays.fill(cArr, c2);
            return new String(cArr);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            StringBuilder sb = new StringBuilder(charSequence.length() * charSequence2.length());
            for (int i2 = 0; i2 < charSequence.length(); i2++) {
                sb.append(charSequence2);
            }
            return sb.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c2) {
            return charSequence.length() == 0 ? "" : String.valueOf(c2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo3604or(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC1011g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return none();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$w */
    private static final class C1027w extends AbstractC1024t {

        /* renamed from: oe */
        static final C1027w f2548oe = new C1027w();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return false;
        }

        private C1027w() {
            super("CharMatcher.none()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i2) {
            Preconditions.checkPositionIndex(i2, charSequence.length());
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c2) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            Preconditions.checkNotNull(charSequence2);
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c2) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimLeadingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimTrailingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo3604or(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC1011g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return any();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$aa */
    static final class C1005aa extends AbstractC1024t {

        /* renamed from: oi */
        static final int f2525oi = Integer.numberOfLeadingZeros(31);

        /* renamed from: oj */
        static final C1005aa f2526oj = new C1005aa();

        C1005aa() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> f2525oi) == c2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            for (int i2 = 0; i2 < 32; i2++) {
                bitSet.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(i2));
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$e */
    private static final class C1009e extends CharMatcher {

        /* renamed from: nN */
        static final CharMatcher f2530nN = new C1009e();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            if (c2 != ' ' && c2 != 133 && c2 != 5760) {
                if (c2 == 8199) {
                    return false;
                }
                if (c2 != 8287 && c2 != 12288 && c2 != 8232 && c2 != 8233) {
                    switch (c2) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c2 >= 8192 && c2 <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }

        private C1009e() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$d */
    private static final class C1008d extends AbstractC1024t {

        /* renamed from: nM */
        static final C1008d f2529nM = new C1008d();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return c2 <= 127;
        }

        C1008d() {
            super("CharMatcher.ascii()");
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$y */
    private static class C1029y extends CharMatcher {

        /* renamed from: oc */
        private final String f2551oc;

        /* renamed from: of */
        private final char[] f2552of;

        /* renamed from: og */
        private final char[] f2553og;

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        C1029y(String str, char[] cArr, char[] cArr2) {
            this.f2551oc = str;
            this.f2552of = cArr;
            this.f2553og = cArr2;
            Preconditions.checkArgument(cArr.length == cArr2.length);
            int i2 = 0;
            while (i2 < cArr.length) {
                Preconditions.checkArgument(cArr[i2] <= cArr2[i2]);
                int i3 = i2 + 1;
                if (i3 < cArr.length) {
                    Preconditions.checkArgument(cArr2[i2] < cArr[i3]);
                }
                i2 = i3;
            }
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            int binarySearch = Arrays.binarySearch(this.f2552of, c2);
            if (binarySearch >= 0) {
                return true;
            }
            int i2 = (~binarySearch) - 1;
            return i2 >= 0 && c2 <= this.f2553og[i2];
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.f2551oc;
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$f */
    private static final class C1010f extends C1029y {

        /* renamed from: nO */
        static final C1010f f2531nO = new C1010f();

        /* renamed from: eW */
        private static char[] m3605eW() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }

        /* renamed from: eX */
        private static char[] m3606eX() {
            char[] cArr = new char[37];
            for (int i2 = 0; i2 < 37; i2++) {
                cArr[i2] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i2) + '\t');
            }
            return cArr;
        }

        private C1010f() {
            super("CharMatcher.digit()", m3605eW(), m3606eX());
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$n */
    private static final class C1018n extends CharMatcher {

        /* renamed from: nW */
        static final C1018n f2540nW = new C1018n();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }

        private C1018n() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Character.isDigit(c2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$p */
    private static final class C1020p extends CharMatcher {

        /* renamed from: nY */
        static final C1020p f2542nY = new C1020p();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }

        private C1020p() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Character.isLetter(c2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$q */
    private static final class C1021q extends CharMatcher {

        /* renamed from: nZ */
        static final C1021q f2543nZ = new C1021q();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }

        private C1021q() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Character.isLetterOrDigit(c2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$s */
    private static final class C1023s extends CharMatcher {

        /* renamed from: ob */
        static final C1023s f2545ob = new C1023s();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }

        private C1023s() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Character.isUpperCase(c2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$r */
    private static final class C1022r extends CharMatcher {

        /* renamed from: oa */
        static final C1022r f2544oa = new C1022r();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }

        private C1022r() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Character.isLowerCase(c2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$o */
    private static final class C1019o extends AbstractC1024t {

        /* renamed from: nX */
        static final C1019o f2541nX = new C1019o();

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return c2 <= 31 || (c2 >= 127 && c2 <= 159);
        }

        private C1019o() {
            super("CharMatcher.javaIsoControl()");
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$j */
    private static final class C1014j extends C1029y {

        /* renamed from: nS */
        static final C1014j f2535nS = new C1014j();

        private C1014j() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$z */
    private static final class C1030z extends C1029y {

        /* renamed from: oh */
        static final C1030z f2554oh = new C1030z();

        private C1030z() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺\ufdff\ufeffￜ".toCharArray());
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$u */
    private static class C1025u extends CharMatcher {

        /* renamed from: od */
        final CharMatcher f2547od;

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        C1025u(CharMatcher charMatcher) {
            this.f2547od = (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return !this.f2547od.matches(c2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return this.f2547od.matchesNoneOf(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return this.f2547od.matchesAllOf(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length() - this.f2547od.countIn(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f2547od.setBits(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return this.f2547od;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.f2547od + ".negate()";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$a */
    private static final class C1004a extends CharMatcher {

        /* renamed from: nI */
        final CharMatcher f2523nI;

        /* renamed from: nJ */
        final CharMatcher f2524nJ;

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        C1004a(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f2523nI = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f2524nJ = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return this.f2523nI.matches(c2) && this.f2524nJ.matches(c2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f2523nI.setBits(bitSet2);
            BitSet bitSet3 = new BitSet();
            this.f2524nJ.setBits(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.f2523nI + ", " + this.f2524nJ + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$x */
    private static final class C1028x extends CharMatcher {

        /* renamed from: nI */
        final CharMatcher f2549nI;

        /* renamed from: nJ */
        final CharMatcher f2550nJ;

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        C1028x(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f2549nI = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f2550nJ = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            this.f2549nI.setBits(bitSet);
            this.f2550nJ.setBits(bitSet);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return this.f2549nI.matches(c2) || this.f2550nJ.matches(c2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.f2549nI + ", " + this.f2550nJ + ")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$k */
    private static final class C1015k extends AbstractC1011g {

        /* renamed from: nT */
        private final char f2536nT;

        C1015k(char c2) {
            this.f2536nT = c2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return c2 == this.f2536nT;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c2) {
            return charSequence.toString().replace(this.f2536nT, c2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f2536nT) ? this : none();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo3604or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f2536nT) ? charMatcher : super.mo3604or(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC1011g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return isNot(this.f2536nT);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f2536nT);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.showCharacter(this.f2536nT) + "')";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$m */
    private static final class C1017m extends AbstractC1011g {

        /* renamed from: nT */
        private final char f2539nT;

        C1017m(char c2) {
            this.f2539nT = c2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return c2 != this.f2539nT;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f2539nT) ? super.and(charMatcher) : charMatcher;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo3604or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f2539nT) ? any() : this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(0, this.f2539nT);
            bitSet.set(this.f2539nT + 1, 65536);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC1011g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return m3603is(this.f2539nT);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.showCharacter(this.f2539nT) + "')";
        }
    }

    private static C1016l isEither(char c2, char c3) {
        return new C1016l(c2, c3);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$l */
    private static final class C1016l extends AbstractC1011g {

        /* renamed from: nU */
        private final char f2537nU;

        /* renamed from: nV */
        private final char f2538nV;

        C1016l(char c2, char c3) {
            this.f2537nU = c2;
            this.f2538nV = c3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return c2 == this.f2537nU || c2 == this.f2538nV;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f2537nU);
            bitSet.set(this.f2538nV);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.showCharacter(this.f2537nU) + CharMatcher.showCharacter(this.f2538nV) + "\")";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$c */
    private static final class C1007c extends CharMatcher {

        /* renamed from: nL */
        private final char[] f2528nL;

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        public C1007c(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f2528nL = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return Arrays.binarySearch(this.f2528nL, c2) >= 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            for (char c2 : this.f2528nL) {
                bitSet.set(c2);
            }
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c2 : this.f2528nL) {
                sb.append(CharMatcher.showCharacter(c2));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$i */
    private static final class C1013i extends AbstractC1011g {

        /* renamed from: nQ */
        private final char f2533nQ;

        /* renamed from: nR */
        private final char f2534nR;

        C1013i(char c2, char c3) {
            Preconditions.checkArgument(c3 >= c2);
            this.f2533nQ = c2;
            this.f2534nR = c3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return this.f2533nQ <= c2 && c2 <= this.f2534nR;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f2533nQ, this.f2534nR + 1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.showCharacter(this.f2533nQ) + "', '" + CharMatcher.showCharacter(this.f2534nR) + "')";
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.base.CharMatcher$h */
    private static final class C1012h extends CharMatcher {

        /* renamed from: nP */
        private final Predicate<? super Character> f2532nP;

        C1012h(Predicate<? super Character> predicate) {
            this.f2532nP = (Predicate) Preconditions.checkNotNull(predicate);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c2) {
            return this.f2532nP.apply(Character.valueOf(c2));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Character ch) {
            return this.f2532nP.apply(Preconditions.checkNotNull(ch));
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f2532nP + ")";
        }
    }
}
