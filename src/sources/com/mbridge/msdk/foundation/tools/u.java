package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Utf8;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: SameBase64Tool.java */
/* loaded from: classes3.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14304a = "u";

    /* renamed from: b, reason: collision with root package name */
    private static Map<Character, Character> f14305b;

    /* renamed from: c, reason: collision with root package name */
    private static Map<Character, Character> f14306c;

    /* renamed from: d, reason: collision with root package name */
    private static char[] f14307d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', SignatureVisitor.EXTENDS, '/'};

    /* renamed from: e, reason: collision with root package name */
    private static byte[] f14308e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    static {
        HashMap hashMap = new HashMap();
        f14306c = hashMap;
        hashMap.put('v', 'A');
        f14306c.put('S', 'B');
        f14306c.put('o', 'C');
        f14306c.put('a', 'D');
        f14306c.put('j', 'E');
        f14306c.put('c', 'F');
        f14306c.put('7', 'G');
        f14306c.put('d', 'H');
        f14306c.put('R', 'I');
        f14306c.put('z', 'J');
        f14306c.put('p', 'K');
        f14306c.put('W', 'L');
        f14306c.put('i', 'M');
        f14306c.put('f', 'N');
        f14306c.put('G', 'O');
        f14306c.put('y', 'P');
        f14306c.put('N', 'Q');
        f14306c.put('x', 'R');
        f14306c.put('Z', 'S');
        f14306c.put('n', 'T');
        f14306c.put('V', 'U');
        f14306c.put('5', 'V');
        f14306c.put('k', 'W');
        f14306c.put(Character.valueOf(SignatureVisitor.EXTENDS), 'X');
        f14306c.put('D', 'Y');
        f14306c.put('H', 'Z');
        f14306c.put('L', 'a');
        f14306c.put('Y', 'b');
        f14306c.put('h', 'c');
        f14306c.put('J', 'd');
        f14306c.put('4', 'e');
        f14306c.put('6', 'f');
        f14306c.put('l', 'g');
        f14306c.put('t', 'h');
        f14306c.put('0', 'i');
        f14306c.put('U', 'j');
        f14306c.put('3', 'k');
        f14306c.put('Q', 'l');
        f14306c.put('r', 'm');
        f14306c.put('g', 'n');
        f14306c.put('E', 'o');
        f14306c.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), 'p');
        f14306c.put('q', 'q');
        f14306c.put('8', 'r');
        f14306c.put('s', 's');
        f14306c.put('w', 't');
        f14306c.put('/', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f14306c.put('X', 'v');
        f14306c.put('M', 'w');
        f14306c.put('e', 'x');
        f14306c.put('B', 'y');
        f14306c.put('A', 'z');
        f14306c.put('T', '0');
        f14306c.put('2', '1');
        f14306c.put('F', '2');
        f14306c.put('b', '3');
        f14306c.put('9', '4');
        f14306c.put('P', '5');
        f14306c.put('1', '6');
        f14306c.put('O', '7');
        f14306c.put('I', '8');
        f14306c.put('K', '9');
        f14306c.put('m', Character.valueOf(SignatureVisitor.EXTENDS));
        f14306c.put('C', '/');
        HashMap hashMap2 = new HashMap();
        f14305b = hashMap2;
        hashMap2.put('A', 'v');
        f14305b.put('B', 'S');
        f14305b.put('C', 'o');
        f14305b.put('D', 'a');
        f14305b.put('E', 'j');
        f14305b.put('F', 'c');
        f14305b.put('G', '7');
        f14305b.put('H', 'd');
        f14305b.put('I', 'R');
        f14305b.put('J', 'z');
        f14305b.put('K', 'p');
        f14305b.put('L', 'W');
        f14305b.put('M', 'i');
        f14305b.put('N', 'f');
        f14305b.put('O', 'G');
        f14305b.put('P', 'y');
        f14305b.put('Q', 'N');
        f14305b.put('R', 'x');
        f14305b.put('S', 'Z');
        f14305b.put('T', 'n');
        f14305b.put('U', 'V');
        f14305b.put('V', '5');
        f14305b.put('W', 'k');
        f14305b.put('X', Character.valueOf(SignatureVisitor.EXTENDS));
        f14305b.put('Y', 'D');
        f14305b.put('Z', 'H');
        f14305b.put('a', 'L');
        f14305b.put('b', 'Y');
        f14305b.put('c', 'h');
        f14305b.put('d', 'J');
        f14305b.put('e', '4');
        f14305b.put('f', '6');
        f14305b.put('g', 'l');
        f14305b.put('h', 't');
        f14305b.put('i', '0');
        f14305b.put('j', 'U');
        f14305b.put('k', '3');
        f14305b.put('l', 'Q');
        f14305b.put('m', 'r');
        f14305b.put('n', 'g');
        f14305b.put('o', 'E');
        f14305b.put('p', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f14305b.put('q', 'q');
        f14305b.put('r', '8');
        f14305b.put('s', 's');
        f14305b.put('t', 'w');
        f14305b.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), '/');
        f14305b.put('v', 'X');
        f14305b.put('w', 'M');
        f14305b.put('x', 'e');
        f14305b.put('y', 'B');
        f14305b.put('z', 'A');
        f14305b.put('0', 'T');
        f14305b.put('1', '2');
        f14305b.put('2', 'F');
        f14305b.put('3', 'b');
        f14305b.put('4', '9');
        f14305b.put('5', 'P');
        f14305b.put('6', '1');
        f14305b.put('7', 'O');
        f14305b.put('8', 'I');
        f14305b.put('9', 'K');
        f14305b.put(Character.valueOf(SignatureVisitor.EXTENDS), 'm');
        f14305b.put('/', 'C');
    }

    private u() {
    }

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : ab.b(str);
    }

    public static String b(String str) {
        return ab.a(str);
    }
}
