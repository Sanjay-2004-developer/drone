package com.iab.omid.library.amazon.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.amazon.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f extends a {
    public f(b.InterfaceC0191b interfaceC0191b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0191b, hashSet, jSONObject, j2);
    }

    private void b(String str) {
        com.iab.omid.library.amazon.internal.c c2 = com.iab.omid.library.amazon.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.amazon.adsession.a aVar : c2.b()) {
                if (this.f8023c.contains(aVar.getAdSessionId())) {
                    aVar.getAdSessionStatePublisher().b(str, this.f8025e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (com.iab.omid.library.amazon.utils.c.h(this.f8024d, this.f8027b.a())) {
            return null;
        }
        this.f8027b.a(this.f8024d);
        return this.f8024d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.amazon.walking.async.b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        }
        super.onPostExecute(str);
    }
}
