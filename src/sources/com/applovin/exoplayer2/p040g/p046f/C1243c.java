package com.applovin.exoplayer2.p040g.p046f;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.p025a.AbstractC0987n;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p046f.C1243c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.f.c */
/* loaded from: classes.dex */
public final class C1243c implements C1212a.a {
    public static final Parcelable.Creator<C1243c> CREATOR = new Parcelable.Creator<C1243c>() { // from class: com.applovin.exoplayer2.g.f.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public C1243c createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, a.class.getClassLoader());
            return new C1243c(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: dB, reason: merged with bridge method [inline-methods] */
        public C1243c[] newArray(int i2) {
            return new C1243c[i2];
        }
    };

    /* renamed from: Ki */
    public final List<a> f4030Ki;

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: F */
    public /* synthetic */ void mo4758F(C0885ac.a aVar) {
        C1212a.a.CC.$default$F(this, aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kE */
    public /* synthetic */ C1468v mo4759kE() {
        return C1212a.a.CC.$default$kE(this);
    }

    @Override // com.applovin.exoplayer2.p040g.C1212a.a
    /* renamed from: kF */
    public /* synthetic */ byte[] mo4760kF() {
        return C1212a.a.CC.$default$kF(this);
    }

    /* renamed from: com.applovin.exoplayer2.g.f.c$a */
    public static final class a implements Parcelable {

        /* renamed from: Kk */
        public final long f4032Kk;

        /* renamed from: Kl */
        public final int f4033Kl;

        /* renamed from: sC */
        public final long f4034sC;

        /* renamed from: Kj */
        public static final Comparator<a> f4031Kj = new Comparator() { // from class: com.applovin.exoplayer2.g.f.c$a$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m4846a;
                m4846a = C1243c.a.m4846a((C1243c.a) obj, (C1243c.a) obj2);
                return m4846a;
            }
        };
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.applovin.exoplayer2.g.f.c.a.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: dC, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i2) {
                return new a[i2];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ int m4846a(a aVar, a aVar2) {
            return AbstractC0987n.m3489fP().mo3497i(aVar.f4034sC, aVar2.f4034sC).mo3497i(aVar.f4032Kk, aVar2.f4032Kk).mo3498r(aVar.f4033Kl, aVar2.f4033Kl).mo3496fQ();
        }

        public a(long j2, long j3, int i2) {
            C1383a.checkArgument(j2 < j3);
            this.f4034sC = j2;
            this.f4032Kk = j3;
            this.f4033Kl = i2;
        }

        public String toString() {
            return C1392ai.m5859a("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f4034sC), Long.valueOf(this.f4032Kk), Integer.valueOf(this.f4033Kl));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4034sC == aVar.f4034sC && this.f4032Kk == aVar.f4032Kk && this.f4033Kl == aVar.f4033Kl;
        }

        public int hashCode() {
            return Objects.hashCode(Long.valueOf(this.f4034sC), Long.valueOf(this.f4032Kk), Integer.valueOf(this.f4033Kl));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeLong(this.f4034sC);
            parcel.writeLong(this.f4032Kk);
            parcel.writeInt(this.f4033Kl);
        }
    }

    public C1243c(List<a> list) {
        this.f4030Ki = list;
        C1383a.checkArgument(!m4843j(list));
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f4030Ki;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f4030Ki.equals(((C1243c) obj).f4030Ki);
    }

    public int hashCode() {
        return this.f4030Ki.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeList(this.f4030Ki);
    }

    /* renamed from: j */
    private static boolean m4843j(List<a> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j2 = list.get(0).f4032Kk;
        for (int i2 = 1; i2 < list.size(); i2++) {
            if (list.get(i2).f4034sC < j2) {
                return true;
            }
            j2 = list.get(i2).f4032Kk;
        }
        return false;
    }
}
