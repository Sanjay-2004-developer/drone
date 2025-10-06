package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzrf extends zzdz {
    private static final int zzd = Float.floatToIntBits(Float.NaN);

    zzrf() {
    }

    private static void zzo(int i2, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i2 * 4.656612875245797E-10d));
        if (floatToIntBits == zzd) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // com.google.android.gms.internal.ads.zzdy
    public final void zze(ByteBuffer byteBuffer) {
        ByteBuffer zzj;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.zzb.zzd;
        if (i3 == 536870912) {
            zzj = zzj((i2 / 3) * 4);
            while (position < limit) {
                zzo(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), zzj);
                position += 3;
            }
        } else if (i3 == 805306368) {
            zzj = zzj(i2);
            while (position < limit) {
                int i4 = byteBuffer.get(position) & 255;
                int i5 = (byteBuffer.get(position + 1) & 255) << 8;
                zzo(i4 | i5 | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), zzj);
                position += 4;
            }
        } else if (i3 == 1342177280) {
            zzj = zzj((i2 / 3) * 4);
            while (position < limit) {
                zzo(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), zzj);
                position += 3;
            }
        } else {
            if (i3 != 1610612736) {
                throw new IllegalStateException();
            }
            zzj = zzj(i2);
            while (position < limit) {
                int i6 = byteBuffer.get(position + 3) & 255;
                int i7 = (byteBuffer.get(position + 2) & 255) << 8;
                zzo(i6 | i7 | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), zzj);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        zzj.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final zzdw zzi(zzdw zzdwVar) throws zzdx {
        int i2 = zzdwVar.zzd;
        int i3 = zzfs.zza;
        if (i2 == 536870912 || i2 == 1342177280 || i2 == 805306368 || i2 == 1610612736) {
            return new zzdw(zzdwVar.zzb, zzdwVar.zzc, 4);
        }
        if (i2 == 4) {
            return zzdw.zza;
        }
        throw new zzdx("Unhandled input format:", zzdwVar);
    }
}
