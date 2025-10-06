package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;

/* compiled from: WhileSelect.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = Opcodes.ARETURN)
@DebugMetadata(m29348c = "kotlinx.coroutines.selects.WhileSelectKt", m29349f = "WhileSelect.kt", m29350i = {0}, m29351l = {41}, m29352m = "whileSelect", m29353n = {"builder"}, m29354s = {"L$0"})
/* loaded from: classes4.dex */
final class WhileSelectKt$whileSelect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    WhileSelectKt$whileSelect$1(Continuation<? super WhileSelectKt$whileSelect$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return WhileSelectKt.whileSelect(null, this);
    }
}
