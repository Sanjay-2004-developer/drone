package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgmd {
    public static final Charset zza = Charset.forName(C7963C.UTF8_NAME);

    public static final zzguk zza(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '!' || charAt > '~') {
                throw new zzgmc("Not a printable ASCII character: " + charAt);
            }
            bArr[i2] = (byte) charAt;
        }
        return zzguk.zzb(bArr);
    }
}
