package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.p433io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Utf8;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: SameBase64Tool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.u */
/* loaded from: classes3.dex */
public class C7746u {

    /* renamed from: a */
    private static final String f21218a = "u";

    /* renamed from: b */
    private static Map<Character, Character> f21219b;

    /* renamed from: c */
    private static Map<Character, Character> f21220c;

    /* renamed from: d */
    private static char[] f21221d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', SignatureVisitor.EXTENDS, '/'};

    /* renamed from: e */
    private static byte[] f21222e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    static {
        HashMap hashMap = new HashMap();
        f21220c = hashMap;
        hashMap.put('v', 'A');
        f21220c.put('S', 'B');
        f21220c.put('o', 'C');
        f21220c.put('a', 'D');
        f21220c.put('j', 'E');
        f21220c.put('c', 'F');
        f21220c.put('7', 'G');
        f21220c.put('d', 'H');
        f21220c.put('R', 'I');
        f21220c.put('z', 'J');
        f21220c.put('p', 'K');
        f21220c.put('W', 'L');
        f21220c.put('i', 'M');
        f21220c.put('f', 'N');
        f21220c.put('G', 'O');
        f21220c.put('y', 'P');
        f21220c.put('N', 'Q');
        f21220c.put('x', 'R');
        f21220c.put('Z', 'S');
        f21220c.put('n', 'T');
        f21220c.put('V', 'U');
        f21220c.put('5', 'V');
        f21220c.put('k', 'W');
        f21220c.put(Character.valueOf(SignatureVisitor.EXTENDS), 'X');
        f21220c.put('D', 'Y');
        f21220c.put('H', 'Z');
        f21220c.put('L', 'a');
        f21220c.put('Y', 'b');
        f21220c.put('h', 'c');
        f21220c.put('J', 'd');
        f21220c.put('4', 'e');
        f21220c.put('6', 'f');
        f21220c.put('l', 'g');
        f21220c.put('t', 'h');
        f21220c.put('0', 'i');
        f21220c.put('U', 'j');
        f21220c.put('3', 'k');
        f21220c.put('Q', 'l');
        f21220c.put('r', 'm');
        f21220c.put('g', 'n');
        f21220c.put('E', 'o');
        f21220c.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), 'p');
        f21220c.put('q', 'q');
        f21220c.put('8', 'r');
        f21220c.put('s', 's');
        f21220c.put('w', 't');
        f21220c.put('/', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f21220c.put('X', 'v');
        f21220c.put('M', 'w');
        f21220c.put('e', 'x');
        f21220c.put('B', 'y');
        f21220c.put('A', 'z');
        f21220c.put('T', '0');
        f21220c.put('2', '1');
        f21220c.put('F', '2');
        f21220c.put('b', '3');
        f21220c.put('9', '4');
        f21220c.put('P', '5');
        f21220c.put('1', '6');
        f21220c.put('O', '7');
        f21220c.put('I', '8');
        f21220c.put('K', '9');
        f21220c.put('m', Character.valueOf(SignatureVisitor.EXTENDS));
        f21220c.put('C', '/');
        HashMap hashMap2 = new HashMap();
        f21219b = hashMap2;
        hashMap2.put('A', 'v');
        f21219b.put('B', 'S');
        f21219b.put('C', 'o');
        f21219b.put('D', 'a');
        f21219b.put('E', 'j');
        f21219b.put('F', 'c');
        f21219b.put('G', '7');
        f21219b.put('H', 'd');
        f21219b.put('I', 'R');
        f21219b.put('J', 'z');
        f21219b.put('K', 'p');
        f21219b.put('L', 'W');
        f21219b.put('M', 'i');
        f21219b.put('N', 'f');
        f21219b.put('O', 'G');
        f21219b.put('P', 'y');
        f21219b.put('Q', 'N');
        f21219b.put('R', 'x');
        f21219b.put('S', 'Z');
        f21219b.put('T', 'n');
        f21219b.put('U', 'V');
        f21219b.put('V', '5');
        f21219b.put('W', 'k');
        f21219b.put('X', Character.valueOf(SignatureVisitor.EXTENDS));
        f21219b.put('Y', 'D');
        f21219b.put('Z', 'H');
        f21219b.put('a', 'L');
        f21219b.put('b', 'Y');
        f21219b.put('c', 'h');
        f21219b.put('d', 'J');
        f21219b.put('e', '4');
        f21219b.put('f', '6');
        f21219b.put('g', 'l');
        f21219b.put('h', 't');
        f21219b.put('i', '0');
        f21219b.put('j', 'U');
        f21219b.put('k', '3');
        f21219b.put('l', 'Q');
        f21219b.put('m', 'r');
        f21219b.put('n', 'g');
        f21219b.put('o', 'E');
        f21219b.put('p', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f21219b.put('q', 'q');
        f21219b.put('r', '8');
        f21219b.put('s', 's');
        f21219b.put('t', 'w');
        f21219b.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), '/');
        f21219b.put('v', 'X');
        f21219b.put('w', 'M');
        f21219b.put('x', 'e');
        f21219b.put('y', 'B');
        f21219b.put('z', 'A');
        f21219b.put('0', 'T');
        f21219b.put('1', '2');
        f21219b.put('2', 'F');
        f21219b.put('3', 'b');
        f21219b.put('4', '9');
        f21219b.put('5', 'P');
        f21219b.put('6', '1');
        f21219b.put('7', 'O');
        f21219b.put('8', 'I');
        f21219b.put('9', 'K');
        f21219b.put(Character.valueOf(SignatureVisitor.EXTENDS), 'm');
        f21219b.put('/', 'C');
    }

    private C7746u() {
    }

    /* renamed from: a */
    public static String m26414a(String str) {
        return TextUtils.isEmpty(str) ? "" : C7713ab.m26202b(str);
    }

    /* renamed from: b */
    public static String m26415b(String str) {
        return C7713ab.m26200a(str);
    }
}
