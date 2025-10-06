package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TimeTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.k */
/* loaded from: classes.dex */
public final class C1959k extends AbstractC1999t<Time> {

    /* renamed from: a */
    public static final InterfaceC2000u f6257a = new InterfaceC2000u() { // from class: com.bykv.vk.openvk.preload.a.b.a.k.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
        /* renamed from: a */
        public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
            if (c1978a.f6427b == Time.class) {
                return new C1959k();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f6258b = new SimpleDateFormat("hh:mm:ss a");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Time mo10716a(C1980a c1980a) throws IOException {
        if (c1980a.mo10746f() == EnumC1981b.NULL) {
            c1980a.mo10751k();
            return null;
        }
        try {
            return new Time(this.f6258b.parse(c1980a.mo10749i()).getTime());
        } catch (ParseException e2) {
            throw new C1997r(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo10717a(C1982c c1982c, Time time) throws IOException {
        c1982c.mo10766b(time == null ? null : this.f6258b.format((Date) time));
    }
}
