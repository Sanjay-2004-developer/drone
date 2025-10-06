package com.applovin.exoplayer2.p040g.p044d;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p040g.AbstractC1245g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.C1222d;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.g.d.a */
/* loaded from: classes.dex */
public final class C1223a extends AbstractC1245g {

    /* renamed from: Jy */
    private static final Pattern f3959Jy = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: Jz */
    private final CharsetDecoder f3961Jz = Charsets.UTF_8.newDecoder();

    /* renamed from: JA */
    private final CharsetDecoder f3960JA = Charsets.ISO_8859_1.newDecoder();

    @Override // com.applovin.exoplayer2.p040g.AbstractC1245g
    /* renamed from: a */
    protected C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer) {
        String m4777l = m4777l(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (m4777l == null) {
            return new C1212a(new C1225c(bArr, null, null));
        }
        Matcher matcher = f3959Jy.matcher(m4777l);
        String str2 = null;
        for (int i2 = 0; matcher.find(i2); i2 = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String lowerCase = Ascii.toLowerCase(group);
                lowerCase.hashCode();
                if (lowerCase.equals("streamurl")) {
                    str2 = group2;
                } else if (lowerCase.equals("streamtitle")) {
                    str = group2;
                }
            }
        }
        return new C1212a(new C1225c(bArr, str, str2));
    }

    /* renamed from: l */
    private String m4777l(ByteBuffer byteBuffer) {
        try {
            return this.f3961Jz.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = this.f3960JA.decode(byteBuffer).toString();
                this.f3960JA.reset();
                byteBuffer.rewind();
                return charBuffer;
            } catch (CharacterCodingException unused2) {
                this.f3960JA.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f3960JA.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f3961Jz.reset();
            byteBuffer.rewind();
        }
    }
}
