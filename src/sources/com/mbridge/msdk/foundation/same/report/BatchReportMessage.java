package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class BatchReportMessage implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = new Parcelable.Creator<BatchReportMessage>() { // from class: com.mbridge.msdk.foundation.same.report.BatchReportMessage.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BatchReportMessage[] newArray(int i2) {
            return new BatchReportMessage[i2];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BatchReportMessage createFromParcel(Parcel parcel) {
            return new BatchReportMessage(parcel);
        }
    };

    /* renamed from: a */
    private String f20868a;

    /* renamed from: b */
    private String f20869b;

    /* renamed from: c */
    private long f20870c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BatchReportMessage(String str, String str2, long j2) {
        this.f20868a = str;
        this.f20869b = str2;
        this.f20870c = j2;
    }

    protected BatchReportMessage(Parcel parcel) {
        this.f20868a = parcel.readString();
        this.f20869b = parcel.readString();
        this.f20870c = parcel.readLong();
    }

    public String getUuid() {
        return this.f20868a;
    }

    public void setUuid(String str) {
        this.f20868a = str;
    }

    public String getReportMessage() {
        return this.f20869b;
    }

    public void setReportMessage(String str) {
        this.f20869b = str;
    }

    public long getTimestamp() {
        return this.f20870c;
    }

    public void setTimestamp(long j2) {
        this.f20870c = j2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f20868a);
        parcel.writeString(this.f20869b);
        parcel.writeLong(this.f20870c);
    }
}
