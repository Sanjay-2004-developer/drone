package com.applovin.exoplayer2.p040g.p045e;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.e.l */
/* loaded from: classes.dex */
public final class C1238l extends AbstractC1234h {
    public static final Parcelable.Creator<C1238l> CREATOR = new Parcelable.Creator<C1238l>() { // from class: com.applovin.exoplayer2.g.e.l.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public C1238l createFromParcel(Parcel parcel) {
            return new C1238l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dx, reason: merged with bridge method [inline-methods] */
        public C1238l[] newArray(int i2) {
            return new C1238l[i2];
        }
    };

    /* renamed from: Jn */
    public final String f4007Jn;

    /* renamed from: oc */
    public final String f4008oc;

    public C1238l(String str, String str2, String str3) {
        super(str);
        this.f4008oc = str2;
        this.f4007Jn = str3;
    }

    C1238l(Parcel parcel) {
        super((String) C1392ai.m5848R(parcel.readString()));
        this.f4008oc = parcel.readString();
        this.f4007Jn = (String) C1392ai.m5848R(parcel.readString());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h, com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public void mo4758F(C0885ac.a aVar) {
        String str = this.f3997do;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c2 = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c2 = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c2 = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c2 = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c2 = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c2 = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c2 = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c2 = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c2 = 11;
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c2 = 14;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c2 = 15;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c2 = 16;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c2 = 17;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c2 = 18;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c2 = 19;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c2 = 20;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c2 = 21;
                    break;
                }
                break;
        }
        try {
            switch (c2) {
                case 0:
                case '\n':
                    aVar.m2528c(this.f4007Jn);
                    break;
                case 1:
                case 11:
                    aVar.m2544i(this.f4007Jn);
                    break;
                case 2:
                case '\f':
                    aVar.m2536e(Integer.valueOf(Integer.parseInt(this.f4007Jn.substring(2, 4)))).m2538f(Integer.valueOf(Integer.parseInt(this.f4007Jn.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    aVar.m2524b(this.f4007Jn);
                    break;
                case 4:
                case 18:
                    aVar.m2532d(this.f4007Jn);
                    break;
                case 5:
                case 19:
                    aVar.m2546j(this.f4007Jn);
                    break;
                case 6:
                case 20:
                    String[] m5914l = C1392ai.m5914l(this.f4007Jn, "/");
                    aVar.m2520a(Integer.valueOf(Integer.parseInt(m5914l[0]))).m2525b(m5914l.length > 1 ? Integer.valueOf(Integer.parseInt(m5914l[1])) : null);
                    break;
                case 7:
                case 16:
                    aVar.m2519a(this.f4007Jn);
                    break;
                case '\b':
                case 15:
                    aVar.m2542h(this.f4007Jn);
                    break;
                case '\t':
                case 21:
                    aVar.m2533d(Integer.valueOf(Integer.parseInt(this.f4007Jn)));
                    break;
                case '\r':
                    List<Integer> m4829Z = m4829Z(this.f4007Jn);
                    int size = m4829Z.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aVar.m2538f(m4829Z.get(2));
                            }
                        }
                        aVar.m2536e(m4829Z.get(1));
                    }
                    aVar.m2533d(m4829Z.get(0));
                    break;
                case 14:
                    List<Integer> m4829Z2 = m4829Z(this.f4007Jn);
                    int size2 = m4829Z2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aVar.m2545i(m4829Z2.get(2));
                            }
                        }
                        aVar.m2543h(m4829Z2.get(1));
                    }
                    aVar.m2540g(m4829Z2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1238l c1238l = (C1238l) obj;
        return C1392ai.m5926r(this.f3997do, c1238l.f3997do) && C1392ai.m5926r(this.f4008oc, c1238l.f4008oc) && C1392ai.m5926r(this.f4007Jn, c1238l.f4007Jn);
    }

    public int hashCode() {
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3997do.hashCode()) * 31;
        String str = this.f4008oc;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4007Jn;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.applovin.exoplayer2.p040g.p045e.AbstractC1234h
    public String toString() {
        return this.f3997do + ": description=" + this.f4008oc + ": value=" + this.f4007Jn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3997do);
        parcel.writeString(this.f4008oc);
        parcel.writeString(this.f4007Jn);
    }

    /* renamed from: Z */
    private static List<Integer> m4829Z(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }
}
