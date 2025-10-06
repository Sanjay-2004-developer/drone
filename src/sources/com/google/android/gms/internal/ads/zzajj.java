package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzajj extends zzajh {
    private zzaji zza;
    private int zzb;
    private boolean zzc;
    private zzadp zzd;
    private zzadn zze;

    zzajj() {
    }

    @Override // com.google.android.gms.internal.ads.zzajh
    protected final long zza(zzfj zzfjVar) {
        if ((zzfjVar.zzI()[0] & 1) == 1) {
            return -1L;
        }
        byte b2 = zzfjVar.zzI()[0];
        zzaji zzajiVar = this.zza;
        zzef.zzb(zzajiVar);
        int i2 = !zzajiVar.zzd[(b2 >> 1) & (255 >>> (8 - zzajiVar.zze))].zza ? zzajiVar.zza.zze : zzajiVar.zza.zzf;
        int i3 = this.zzc ? (this.zzb + i2) / 4 : 0;
        if (zzfjVar.zzb() < zzfjVar.zzd() + 4) {
            byte[] copyOf = Arrays.copyOf(zzfjVar.zzI(), zzfjVar.zzd() + 4);
            zzfjVar.zzE(copyOf, copyOf.length);
        } else {
            zzfjVar.zzF(zzfjVar.zzd() + 4);
        }
        long j2 = i3;
        byte[] zzI = zzfjVar.zzI();
        zzI[zzfjVar.zzd() - 4] = (byte) (j2 & 255);
        zzI[zzfjVar.zzd() - 3] = (byte) ((j2 >>> 8) & 255);
        zzI[zzfjVar.zzd() - 2] = (byte) ((j2 >>> 16) & 255);
        zzI[zzfjVar.zzd() - 1] = (byte) ((j2 >>> 24) & 255);
        this.zzc = true;
        this.zzb = i2;
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzajh
    protected final void zzb(boolean z) {
        super.zzb(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzajh
    protected final void zzi(long j2) {
        super.zzi(j2);
        this.zzc = j2 != 0;
        zzadp zzadpVar = this.zzd;
        this.zzb = zzadpVar != null ? zzadpVar.zze : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzajh
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected final boolean zzc(zzfj zzfjVar, long j2, zzaje zzajeVar) throws IOException {
        zzaji zzajiVar;
        int i2;
        int i3;
        int i4;
        int i5;
        zzadp zzadpVar;
        long j3;
        if (this.zza != null) {
            zzajeVar.zza.getClass();
            return false;
        }
        zzadp zzadpVar2 = this.zzd;
        int i6 = 4;
        if (zzadpVar2 == null) {
            zzadq.zzd(1, zzfjVar, false);
            int zzi = zzfjVar.zzi();
            int zzl = zzfjVar.zzl();
            int zzi2 = zzfjVar.zzi();
            int zzh = zzfjVar.zzh();
            int i7 = zzh <= 0 ? -1 : zzh;
            int zzh2 = zzfjVar.zzh();
            int i8 = zzh2 <= 0 ? -1 : zzh2;
            int zzh3 = zzfjVar.zzh();
            int i9 = zzh3 <= 0 ? -1 : zzh3;
            int zzl2 = zzfjVar.zzl();
            this.zzd = new zzadp(zzi, zzl, zzi2, i7, i8, i9, (int) Math.pow(2.0d, zzl2 & 15), (int) Math.pow(2.0d, (zzl2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), 1 == (zzfjVar.zzl() & 1), Arrays.copyOf(zzfjVar.zzI(), zzfjVar.zzd()));
        } else {
            zzadn zzadnVar = this.zze;
            if (zzadnVar == null) {
                this.zze = zzadq.zzc(zzfjVar, true, true);
            } else {
                byte[] bArr = new byte[zzfjVar.zzd()];
                System.arraycopy(zzfjVar.zzI(), 0, bArr, 0, zzfjVar.zzd());
                int i10 = zzadpVar2.zza;
                int i11 = 5;
                zzadq.zzd(5, zzfjVar, false);
                int zzl3 = zzfjVar.zzl() + 1;
                zzadm zzadmVar = new zzadm(zzfjVar.zzI());
                zzadmVar.zzc(zzfjVar.zzc() * 8);
                int i12 = 0;
                while (true) {
                    int i13 = 2;
                    int i14 = 16;
                    if (i12 >= zzl3) {
                        zzadp zzadpVar3 = zzadpVar2;
                        int i15 = 6;
                        int zzb = zzadmVar.zzb(6) + 1;
                        for (int i16 = 0; i16 < zzb; i16++) {
                            if (zzadmVar.zzb(16) != 0) {
                                throw zzcf.zza("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int zzb2 = zzadmVar.zzb(6) + 1;
                        int i18 = 0;
                        while (true) {
                            int i19 = 3;
                            if (i18 < zzb2) {
                                int zzb3 = zzadmVar.zzb(i14);
                                if (zzb3 == 0) {
                                    i4 = zzb2;
                                    int i20 = 8;
                                    zzadmVar.zzc(8);
                                    zzadmVar.zzc(16);
                                    zzadmVar.zzc(16);
                                    zzadmVar.zzc(6);
                                    zzadmVar.zzc(8);
                                    int zzb4 = zzadmVar.zzb(4) + 1;
                                    int i21 = 0;
                                    while (i21 < zzb4) {
                                        zzadmVar.zzc(i20);
                                        i21++;
                                        i20 = 8;
                                    }
                                } else {
                                    if (zzb3 != i17) {
                                        throw zzcf.zza("floor type greater than 1 not decodable: " + zzb3, null);
                                    }
                                    int zzb5 = zzadmVar.zzb(i11);
                                    int[] iArr = new int[zzb5];
                                    int i22 = -1;
                                    for (int i23 = 0; i23 < zzb5; i23++) {
                                        int zzb6 = zzadmVar.zzb(4);
                                        iArr[i23] = zzb6;
                                        if (zzb6 > i22) {
                                            i22 = zzb6;
                                        }
                                    }
                                    int i24 = i22 + 1;
                                    int[] iArr2 = new int[i24];
                                    int i25 = 0;
                                    while (i25 < i24) {
                                        iArr2[i25] = zzadmVar.zzb(i19) + 1;
                                        int zzb7 = zzadmVar.zzb(i13);
                                        if (zzb7 > 0) {
                                            i5 = 8;
                                            zzadmVar.zzc(8);
                                        } else {
                                            i5 = 8;
                                        }
                                        int i26 = zzb2;
                                        int i27 = 0;
                                        for (int i28 = 1; i27 < (i28 << zzb7); i28 = 1) {
                                            zzadmVar.zzc(i5);
                                            i27++;
                                            i5 = 8;
                                        }
                                        i25++;
                                        zzb2 = i26;
                                        i13 = 2;
                                        i19 = 3;
                                    }
                                    i4 = zzb2;
                                    zzadmVar.zzc(2);
                                    int zzb8 = zzadmVar.zzb(4);
                                    int i29 = 0;
                                    int i30 = 0;
                                    for (int i31 = 0; i31 < zzb5; i31++) {
                                        i29 += iArr2[iArr[i31]];
                                        while (i30 < i29) {
                                            zzadmVar.zzc(zzb8);
                                            i30++;
                                        }
                                    }
                                }
                                i18++;
                                zzb2 = i4;
                                i15 = 6;
                                i14 = 16;
                                i13 = 2;
                                i17 = 1;
                                i11 = 5;
                            } else {
                                int i32 = 1;
                                int zzb9 = zzadmVar.zzb(i15) + 1;
                                int i33 = 0;
                                while (i33 < zzb9) {
                                    if (zzadmVar.zzb(16) > 2) {
                                        throw zzcf.zza("residueType greater than 2 is not decodable", null);
                                    }
                                    zzadmVar.zzc(24);
                                    zzadmVar.zzc(24);
                                    zzadmVar.zzc(24);
                                    int zzb10 = zzadmVar.zzb(i15) + i32;
                                    int i34 = 8;
                                    zzadmVar.zzc(8);
                                    int[] iArr3 = new int[zzb10];
                                    for (int i35 = 0; i35 < zzb10; i35++) {
                                        iArr3[i35] = ((zzadmVar.zzd() ? zzadmVar.zzb(5) : 0) * 8) + zzadmVar.zzb(3);
                                    }
                                    int i36 = 0;
                                    while (i36 < zzb10) {
                                        int i37 = 0;
                                        while (i37 < i34) {
                                            if ((iArr3[i36] & (1 << i37)) != 0) {
                                                zzadmVar.zzc(i34);
                                            }
                                            i37++;
                                            i34 = 8;
                                        }
                                        i36++;
                                        i34 = 8;
                                    }
                                    i33++;
                                    i15 = 6;
                                    i32 = 1;
                                }
                                int zzb11 = zzadmVar.zzb(i15) + 1;
                                for (int i38 = 0; i38 < zzb11; i38++) {
                                    int zzb12 = zzadmVar.zzb(16);
                                    if (zzb12 != 0) {
                                        zzez.zzc("VorbisUtil", "mapping type other than 0 not supported: " + zzb12);
                                    } else {
                                        if (zzadmVar.zzd()) {
                                            i2 = 1;
                                            i3 = zzadmVar.zzb(4) + 1;
                                        } else {
                                            i2 = 1;
                                            i3 = 1;
                                        }
                                        if (zzadmVar.zzd()) {
                                            int zzb13 = zzadmVar.zzb(8) + i2;
                                            for (int i39 = 0; i39 < zzb13; i39++) {
                                                int i40 = i10 - 1;
                                                zzadmVar.zzc(zzadq.zza(i40));
                                                zzadmVar.zzc(zzadq.zza(i40));
                                            }
                                        }
                                        if (zzadmVar.zzb(2) != 0) {
                                            throw zzcf.zza("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (i3 > 1) {
                                            for (int i41 = 0; i41 < i10; i41++) {
                                                zzadmVar.zzc(4);
                                            }
                                        }
                                        for (int i42 = 0; i42 < i3; i42++) {
                                            zzadmVar.zzc(8);
                                            zzadmVar.zzc(8);
                                            zzadmVar.zzc(8);
                                        }
                                    }
                                }
                                int zzb14 = zzadmVar.zzb(6) + 1;
                                zzado[] zzadoVarArr = new zzado[zzb14];
                                for (int i43 = 0; i43 < zzb14; i43++) {
                                    zzadoVarArr[i43] = new zzado(zzadmVar.zzd(), zzadmVar.zzb(16), zzadmVar.zzb(16), zzadmVar.zzb(8));
                                }
                                if (!zzadmVar.zzd()) {
                                    throw zzcf.zza("framing bit after modes not set as expected", null);
                                }
                                zzajiVar = new zzaji(zzadpVar3, zzadnVar, bArr, zzadoVarArr, zzadq.zza(zzb14 - 1));
                            }
                        }
                    } else {
                        if (zzadmVar.zzb(24) != 5653314) {
                            throw zzcf.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzadmVar.zza(), null);
                        }
                        int zzb15 = zzadmVar.zzb(16);
                        int zzb16 = zzadmVar.zzb(24);
                        if (zzadmVar.zzd()) {
                            zzadmVar.zzc(5);
                            for (int i44 = 0; i44 < zzb16; i44 += zzadmVar.zzb(zzadq.zza(zzb16 - i44))) {
                            }
                        } else {
                            boolean zzd = zzadmVar.zzd();
                            for (int i45 = 0; i45 < zzb16; i45++) {
                                if (!zzd) {
                                    zzadmVar.zzc(5);
                                } else if (zzadmVar.zzd()) {
                                    zzadmVar.zzc(5);
                                }
                            }
                        }
                        int zzb17 = zzadmVar.zzb(i6);
                        if (zzb17 > 2) {
                            throw zzcf.zza("lookup type greater than 2 not decodable: " + zzb17, null);
                        }
                        if (zzb17 == 1) {
                            i13 = zzb17;
                        } else if (zzb17 != 2) {
                            zzadpVar = zzadpVar2;
                            i12++;
                            zzadpVar2 = zzadpVar;
                            i6 = 4;
                        }
                        zzadmVar.zzc(32);
                        zzadmVar.zzc(32);
                        int zzb18 = zzadmVar.zzb(i6) + 1;
                        zzadmVar.zzc(1);
                        if (i13 != 1) {
                            zzadpVar = zzadpVar2;
                            j3 = zzb15 * zzb16;
                        } else if (zzb15 != 0) {
                            zzadpVar = zzadpVar2;
                            j3 = (long) Math.floor(Math.pow(zzb16, 1.0d / zzb15));
                        } else {
                            zzadpVar = zzadpVar2;
                            j3 = 0;
                        }
                        zzadmVar.zzc((int) (j3 * zzb18));
                        i12++;
                        zzadpVar2 = zzadpVar;
                        i6 = 4;
                    }
                }
            }
        }
        zzajiVar = null;
        this.zza = zzajiVar;
        if (zzajiVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        zzadp zzadpVar4 = zzajiVar.zza;
        arrayList.add(zzadpVar4.zzg);
        arrayList.add(zzajiVar.zzc);
        zzcb zzb19 = zzadq.zzb(zzfwu.zzk(zzajiVar.zzb.zzb));
        zzak zzakVar = new zzak();
        zzakVar.zzU(MimeTypes.AUDIO_VORBIS);
        zzakVar.zzx(zzadpVar4.zzd);
        zzakVar.zzQ(zzadpVar4.zzc);
        zzakVar.zzy(zzadpVar4.zza);
        zzakVar.zzV(zzadpVar4.zzb);
        zzakVar.zzK(arrayList);
        zzakVar.zzO(zzb19);
        zzajeVar.zza = zzakVar.zzac();
        return true;
    }
}
