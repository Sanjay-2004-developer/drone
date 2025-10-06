package com.adcolony.sdk;

import com.adcolony.adcolonysdk.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p433io.CloseableKt;

/* renamed from: com.adcolony.sdk.g */
/* loaded from: classes.dex */
public final class C0671g {

    /* renamed from: e */
    public static final a f477e = new a(null);

    /* renamed from: f */
    private static final Map<String, String> f478f = MapsKt.mutableMapOf(TuplesKt.m29331to("default", "truefalse"), TuplesKt.m29331to(BuildConfig.LAUNCH_REQ_DICT_ID, BuildConfig.LAUNCH_REQ_DICT), TuplesKt.m29331to(BuildConfig.LAUNCH_RESP_DICT_ID, BuildConfig.LAUNCH_RESP_DICT));

    /* renamed from: a */
    private final String f479a;

    /* renamed from: b */
    private final String f480b;

    /* renamed from: c */
    private final String f481c;

    /* renamed from: d */
    private final String f482d;

    /* renamed from: com.adcolony.sdk.g$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Map<String, String> m507a() {
            return C0671g.f478f;
        }

        @JvmStatic
        /* renamed from: a */
        public final void m508a(Map<String, String> map) {
            synchronized (m507a()) {
                C0671g.f477e.m507a().putAll(map);
                Unit unit = Unit.INSTANCE;
            }
        }

        @JvmStatic
        /* renamed from: a */
        public final C0671g m506a(String str, String str2) {
            C0671g c0671g;
            if (str == null || str2 == null) {
                return null;
            }
            synchronized (m507a()) {
                a aVar = C0671g.f477e;
                if (!aVar.m507a().containsKey(str)) {
                    str = "default";
                }
                if (!aVar.m507a().containsKey(str2)) {
                    str2 = "default";
                }
                c0671g = new C0671g(str, str2, aVar.m507a().get(str), aVar.m507a().get(str2));
            }
            return c0671g;
        }
    }

    public C0671g(String str, String str2, String str3, String str4) {
        this.f479a = str;
        this.f480b = str2;
        this.f481c = str3;
        this.f482d = str4;
    }

    @JvmStatic
    /* renamed from: a */
    public static final C0671g m496a(String str, String str2) {
        return f477e.m506a(str, str2);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m498a(Map<String, String> map) {
        f477e.m508a(map);
    }

    /* renamed from: b */
    public final String m503b() {
        return this.f479a;
    }

    /* renamed from: c */
    public final String m505c() {
        return this.f480b;
    }

    /* renamed from: a */
    public final byte[] m501a(String str) throws UnsupportedEncodingException {
        return m502a(str.getBytes(C0674h.f508a));
    }

    /* renamed from: b */
    public final String m504b(byte[] bArr) throws DataFormatException, UnsupportedEncodingException, IllegalArgumentException {
        return m500b(bArr, this.f482d);
    }

    /* renamed from: b */
    private final String m500b(byte[] bArr, String str) throws DataFormatException, UnsupportedEncodingException, IllegalArgumentException {
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr2 = new byte[512];
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, inflater.inflate(bArr2));
                    if (inflater.needsDictionary()) {
                        Charset charset = C0674h.f508a;
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        inflater.setDictionary(str.getBytes(charset));
                    }
                }
                String str2 = new String(byteArrayOutputStream.toByteArray(), C0674h.f508a);
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return str2;
            } finally {
            }
        } finally {
            inflater.end();
        }
    }

    /* renamed from: a */
    public final byte[] m502a(byte[] bArr) throws UnsupportedEncodingException {
        return m499a(bArr, this.f481c);
    }

    /* renamed from: a */
    private final byte[] m499a(byte[] bArr, String str) throws UnsupportedEncodingException {
        Deflater deflater = new Deflater();
        try {
            Charset charset = C0674h.f508a;
            if (str != null) {
                deflater.setDictionary(str.getBytes(charset));
                deflater.setInput(bArr);
                deflater.finish();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr2 = new byte[512];
                    while (!deflater.finished()) {
                        byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    return byteArray;
                } finally {
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } finally {
            deflater.end();
        }
    }
}
