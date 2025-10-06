package com.google.android.gms.internal.ads;

import com.amazon.device.ads.DtbConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzabf {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, Opcodes.IF_ICMPNE, 192, 224, 256, DtbConstants.DEFAULT_PLAYER_WIDTH, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, 121, Opcodes.F2I, Opcodes.FRETURN, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return zzb[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b2 = bArr[4];
            return zzf((b2 & 192) >> 6, b2 & Utf8.REPLACEMENT_BYTE);
        }
        int i2 = bArr[2] & 7;
        int i3 = ((bArr[3] & 255) | (i2 << 8)) + 1;
        return i3 + i3;
    }

    public static zzam zzc(zzfj zzfjVar, String str, String str2, zzad zzadVar) {
        zzfi zzfiVar = new zzfi();
        zzfiVar.zzh(zzfjVar);
        int i2 = zzc[zzfiVar.zzd(2)];
        zzfiVar.zzl(8);
        int i3 = zze[zzfiVar.zzd(3)];
        if (zzfiVar.zzd(1) != 0) {
            i3++;
        }
        int i4 = zzf[zzfiVar.zzd(5)] * 1000;
        zzfiVar.zze();
        zzfjVar.zzG(zzfiVar.zzb());
        zzak zzakVar = new zzak();
        zzakVar.zzJ(str);
        zzakVar.zzU(MimeTypes.AUDIO_AC3);
        zzakVar.zzy(i3);
        zzakVar.zzV(i2);
        zzakVar.zzD(zzadVar);
        zzakVar.zzM(str2);
        zzakVar.zzx(i4);
        zzakVar.zzQ(i4);
        return zzakVar.zzac();
    }

    public static zzam zzd(zzfj zzfjVar, String str, String str2, zzad zzadVar) {
        String str3;
        zzfi zzfiVar = new zzfi();
        zzfiVar.zzh(zzfjVar);
        int zzd2 = zzfiVar.zzd(13) * 1000;
        zzfiVar.zzl(3);
        int i2 = zzc[zzfiVar.zzd(2)];
        zzfiVar.zzl(10);
        int i3 = zze[zzfiVar.zzd(3)];
        if (zzfiVar.zzd(1) != 0) {
            i3++;
        }
        zzfiVar.zzl(3);
        int zzd3 = zzfiVar.zzd(4);
        zzfiVar.zzl(1);
        if (zzd3 > 0) {
            zzfiVar.zzl(6);
            if (zzfiVar.zzd(1) != 0) {
                i3 += 2;
            }
            zzfiVar.zzl(1);
        }
        if (zzfiVar.zza() > 7) {
            zzfiVar.zzl(7);
            if (zzfiVar.zzd(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
                zzfiVar.zze();
                zzfjVar.zzG(zzfiVar.zzb());
                zzak zzakVar = new zzak();
                zzakVar.zzJ(str);
                zzakVar.zzU(str3);
                zzakVar.zzy(i3);
                zzakVar.zzV(i2);
                zzakVar.zzD(zzadVar);
                zzakVar.zzM(str2);
                zzakVar.zzQ(zzd2);
                return zzakVar.zzac();
            }
        }
        str3 = MimeTypes.AUDIO_E_AC3;
        zzfiVar.zze();
        zzfjVar.zzG(zzfiVar.zzb());
        zzak zzakVar2 = new zzak();
        zzakVar2.zzJ(str);
        zzakVar2.zzU(str3);
        zzakVar2.zzy(i3);
        zzakVar2.zzV(i2);
        zzakVar2.zzD(zzadVar);
        zzakVar2.zzM(str2);
        zzakVar2.zzQ(zzd2);
        return zzakVar2.zzac();
    }

    public static zzabe zze(zzfi zzfiVar) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int zzc2 = zzfiVar.zzc();
        zzfiVar.zzl(40);
        int zzd2 = zzfiVar.zzd(5);
        zzfiVar.zzj(zzc2);
        int i13 = -1;
        if (zzd2 > 10) {
            zzfiVar.zzl(16);
            int zzd3 = zzfiVar.zzd(2);
            if (zzd3 == 0) {
                i13 = 0;
            } else if (zzd3 == 1) {
                i13 = 1;
            } else if (zzd3 == 2) {
                i13 = 2;
            }
            zzfiVar.zzl(3);
            int zzd4 = zzfiVar.zzd(11) + 1;
            int zzd5 = zzfiVar.zzd(2);
            if (zzd5 == 3) {
                i9 = zzd[zzfiVar.zzd(2)];
                i8 = 3;
                i10 = 6;
            } else {
                int zzd6 = zzfiVar.zzd(2);
                int i14 = zzb[zzd6];
                i8 = zzd6;
                i9 = zzc[zzd5];
                i10 = i14;
            }
            int i15 = zzd4 + zzd4;
            int i16 = (i15 * i9) / (i10 * 32);
            int zzd7 = zzfiVar.zzd(3);
            boolean zzn = zzfiVar.zzn();
            int i17 = zze[zzd7] + (zzn ? 1 : 0);
            zzfiVar.zzl(10);
            if (zzfiVar.zzn()) {
                zzfiVar.zzl(8);
            }
            if (zzd7 == 0) {
                zzfiVar.zzl(5);
                if (zzfiVar.zzn()) {
                    zzfiVar.zzl(8);
                }
                i11 = 0;
                zzd7 = 0;
            } else {
                i11 = zzd7;
            }
            if (i13 == 1) {
                if (zzfiVar.zzn()) {
                    zzfiVar.zzl(16);
                }
                i12 = 1;
            } else {
                i12 = i13;
            }
            if (zzfiVar.zzn()) {
                if (i11 > 2) {
                    zzfiVar.zzl(2);
                }
                if ((i11 & 1) != 0 && i11 > 2) {
                    zzfiVar.zzl(6);
                }
                if ((i11 & 4) != 0) {
                    zzfiVar.zzl(6);
                }
                if (zzn && zzfiVar.zzn()) {
                    zzfiVar.zzl(5);
                }
                if (i12 == 0) {
                    if (zzfiVar.zzn()) {
                        zzfiVar.zzl(6);
                    }
                    if (i11 == 0 && zzfiVar.zzn()) {
                        zzfiVar.zzl(6);
                    }
                    if (zzfiVar.zzn()) {
                        zzfiVar.zzl(6);
                    }
                    int zzd8 = zzfiVar.zzd(2);
                    if (zzd8 == 1) {
                        zzfiVar.zzl(5);
                    } else if (zzd8 == 2) {
                        zzfiVar.zzl(12);
                    } else if (zzd8 == 3) {
                        int zzd9 = zzfiVar.zzd(5);
                        if (zzfiVar.zzn()) {
                            zzfiVar.zzl(5);
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(4);
                            }
                            if (zzfiVar.zzn()) {
                                if (zzfiVar.zzn()) {
                                    zzfiVar.zzl(4);
                                }
                                if (zzfiVar.zzn()) {
                                    zzfiVar.zzl(4);
                                }
                            }
                        }
                        if (zzfiVar.zzn()) {
                            zzfiVar.zzl(5);
                            if (zzfiVar.zzn()) {
                                zzfiVar.zzl(7);
                                if (zzfiVar.zzn()) {
                                    zzfiVar.zzl(8);
                                }
                            }
                        }
                        zzfiVar.zzl((zzd9 + 2) * 8);
                        zzfiVar.zze();
                    }
                    if (i11 < 2) {
                        if (zzfiVar.zzn()) {
                            zzfiVar.zzl(14);
                        }
                        if (zzd7 == 0 && zzfiVar.zzn()) {
                            zzfiVar.zzl(14);
                        }
                    }
                    if (zzfiVar.zzn()) {
                        if (i8 == 0) {
                            zzfiVar.zzl(5);
                            i12 = 0;
                            i8 = 0;
                        } else {
                            for (int i18 = 0; i18 < i10; i18++) {
                                if (zzfiVar.zzn()) {
                                    zzfiVar.zzl(5);
                                }
                            }
                        }
                    }
                    i12 = 0;
                }
            }
            if (zzfiVar.zzn()) {
                zzfiVar.zzl(5);
                if (i11 == 2) {
                    zzfiVar.zzl(4);
                    i11 = 2;
                }
                if (i11 >= 6) {
                    zzfiVar.zzl(2);
                }
                if (zzfiVar.zzn()) {
                    zzfiVar.zzl(8);
                }
                if (i11 == 0 && zzfiVar.zzn()) {
                    zzfiVar.zzl(8);
                }
                if (zzd5 < 3) {
                    zzfiVar.zzk();
                }
            }
            if (i12 == 0 && i8 != 3) {
                zzfiVar.zzk();
            }
            if (i12 == 2 && (i8 == 3 || zzfiVar.zzn())) {
                zzfiVar.zzl(6);
            }
            str = (zzfiVar.zzn() && zzfiVar.zzd(6) == 1 && zzfiVar.zzd(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i6 = i13;
            i3 = i15;
            i4 = i9;
            i7 = i10 * 256;
            i2 = i16;
            i5 = i17;
        } else {
            zzfiVar.zzl(32);
            int zzd10 = zzfiVar.zzd(2);
            String str2 = zzd10 == 3 ? null : MimeTypes.AUDIO_AC3;
            int zzd11 = zzfiVar.zzd(6);
            int i19 = zzf[zzd11 / 2] * 1000;
            int zzf2 = zzf(zzd10, zzd11);
            zzfiVar.zzl(8);
            int zzd12 = zzfiVar.zzd(3);
            if ((zzd12 & 1) != 0 && zzd12 != 1) {
                zzfiVar.zzl(2);
            }
            if ((zzd12 & 4) != 0) {
                zzfiVar.zzl(2);
            }
            if (zzd12 == 2) {
                zzfiVar.zzl(2);
            }
            str = str2;
            i2 = i19;
            i3 = zzf2;
            i4 = zzd10 < 3 ? zzc[zzd10] : -1;
            i5 = zze[zzd12] + (zzfiVar.zzn() ? 1 : 0);
            i6 = -1;
            i7 = 1536;
        }
        return new zzabe(str, i6, i5, i4, i3, i7, i2, null);
    }

    private static int zzf(int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || (i4 = i3 >> 1) >= 19) {
            return -1;
        }
        int i5 = zzc[i2];
        if (i5 == 44100) {
            int i6 = zzg[i4] + (i3 & 1);
            return i6 + i6;
        }
        int i7 = zzf[i4];
        return i5 == 32000 ? i7 * 6 : i7 * 4;
    }
}
