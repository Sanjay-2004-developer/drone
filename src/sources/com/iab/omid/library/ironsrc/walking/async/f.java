package com.iab.omid.library.ironsrc.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f extends a {
    public f(b.InterfaceC0204b interfaceC0204b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0204b, hashSet, jSONObject, j2);
    }

    private void b(String str) {
        com.iab.omid.library.ironsrc.internal.c c2 = com.iab.omid.library.ironsrc.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.ironsrc.adsession.a aVar : c2.b()) {
                if (this.f8581c.contains(aVar.getAdSessionId())) {
                    aVar.getAdSessionStatePublisher().b(str, this.f8583e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.ironsrc.utils.c.h(this.f8582d, this.f8585b.a())) {
            return null;
        }
        this.f8585b.a(this.f8582d);
        return this.f8582d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.ironsrc.walking.async.b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
