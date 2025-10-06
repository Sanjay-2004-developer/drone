package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzajv implements zzalj {
    private final List zza;

    public zzajv() {
        this(0);
    }

    public zzajv(int i2, List list) {
        this.zza = list;
    }

    private final zzakz zzb(zzali zzaliVar) {
        return new zzakz(zzd(zzaliVar));
    }

    private final zzaln zzc(zzali zzaliVar) {
        return new zzaln(zzd(zzaliVar));
    }

    private final List zzd(zzali zzaliVar) {
        String str;
        int i2;
        List list;
        zzfj zzfjVar = new zzfj(zzaliVar.zzd);
        List list2 = this.zza;
        while (zzfjVar.zza() > 0) {
            int zzl = zzfjVar.zzl();
            int zzc = zzfjVar.zzc() + zzfjVar.zzl();
            if (zzl == 134) {
                list2 = new ArrayList();
                int zzl2 = zzfjVar.zzl() & 31;
                for (int i3 = 0; i3 < zzl2; i3++) {
                    String zzy = zzfjVar.zzy(3, zzftl.zzc);
                    int zzl3 = zzfjVar.zzl();
                    boolean z = (zzl3 & 128) != 0;
                    if (z) {
                        i2 = zzl3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte zzl4 = (byte) zzfjVar.zzl();
                    zzfjVar.zzH(1);
                    if (z) {
                        int i4 = zzl4 & 64;
                        int i5 = zzeh.zza;
                        list = Collections.singletonList(i4 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    zzak zzakVar = new zzak();
                    zzakVar.zzU(str);
                    zzakVar.zzM(zzy);
                    zzakVar.zzw(i2);
                    zzakVar.zzK(list);
                    list2.add(zzakVar.zzac());
                }
            }
            zzfjVar.zzG(zzc);
        }
        return list2;
    }

    @Override // com.google.android.gms.internal.ads.zzalj
    public final zzall zza(int i2, zzali zzaliVar) {
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new zzakp(new zzakm(zzaliVar.zzb));
            }
            if (i2 == 21) {
                return new zzakp(new zzakk());
            }
            if (i2 == 27) {
                return new zzakp(new zzakh(zzb(zzaliVar), false, false));
            }
            if (i2 == 36) {
                return new zzakp(new zzakj(zzb(zzaliVar)));
            }
            if (i2 == 89) {
                return new zzakp(new zzajx(zzaliVar.zzc));
            }
            if (i2 == 138) {
                return new zzakp(new zzajw(zzaliVar.zzb));
            }
            if (i2 == 172) {
                return new zzakp(new zzajr(zzaliVar.zzb));
            }
            if (i2 == 257) {
                return new zzaky(new zzako("application/vnd.dvb.ait"));
            }
            if (i2 != 128) {
                if (i2 != 129) {
                    if (i2 == 134) {
                        return new zzaky(new zzako(MimeTypes.APPLICATION_SCTE35));
                    }
                    if (i2 != 135) {
                        switch (i2) {
                            case 15:
                                return new zzakp(new zzaju(false, zzaliVar.zzb));
                            case 16:
                                return new zzakp(new zzakd(zzc(zzaliVar)));
                            case 17:
                                return new zzakp(new zzakl(zzaliVar.zzb));
                            default:
                                return null;
                        }
                    }
                }
                return new zzakp(new zzajo(zzaliVar.zzb));
            }
        }
        return new zzakp(new zzaka(zzc(zzaliVar)));
    }

    public zzajv(int i2) {
        this.zza = zzfwu.zzl();
    }
}
