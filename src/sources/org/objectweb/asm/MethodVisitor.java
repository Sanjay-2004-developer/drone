package org.objectweb.asm;

/* loaded from: classes4.dex */
public abstract class MethodVisitor {
    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    protected final int api;

    /* renamed from: mv */
    protected MethodVisitor f25122mv;

    public MethodVisitor(int i2) {
        this(i2, null);
    }

    public MethodVisitor(int i2, MethodVisitor methodVisitor) {
        if (i2 != 589824 && i2 != 524288 && i2 != 458752 && i2 != 393216 && i2 != 327680 && i2 != 262144 && i2 != 17432576) {
            throw new IllegalArgumentException("Unsupported api " + i2);
        }
        if (i2 == 17432576) {
            Constants.checkAsmExperimental(this);
        }
        this.api = i2;
        this.f25122mv = methodVisitor;
    }

    public void visitParameter(String str, int i2) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitParameter(str, i2);
        }
    }

    public AnnotationVisitor visitAnnotationDefault() {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitAnnotationDefault();
        }
        return null;
    }

    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitAnnotation(str, z);
        }
        return null;
    }

    public AnnotationVisitor visitTypeAnnotation(int i2, TypePath typePath, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitTypeAnnotation(i2, typePath, str, z);
        }
        return null;
    }

    public void visitAnnotableParameterCount(int i2, boolean z) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitAnnotableParameterCount(i2, z);
        }
    }

    public AnnotationVisitor visitParameterAnnotation(int i2, String str, boolean z) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitParameterAnnotation(i2, str, z);
        }
        return null;
    }

    public void visitAttribute(Attribute attribute) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitAttribute(attribute);
        }
    }

    public void visitCode() {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitCode();
        }
    }

    public void visitFrame(int i2, int i3, Object[] objArr, int i4, Object[] objArr2) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitFrame(i2, i3, objArr, i4, objArr2);
        }
    }

    public void visitInsn(int i2) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitInsn(i2);
        }
    }

    public void visitIntInsn(int i2, int i3) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitIntInsn(i2, i3);
        }
    }

    public void visitVarInsn(int i2, int i3) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitVarInsn(i2, i3);
        }
    }

    public void visitTypeInsn(int i2, String str) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitTypeInsn(i2, str);
        }
    }

    public void visitFieldInsn(int i2, String str, String str2, String str3) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitFieldInsn(i2, str, str2, str3);
        }
    }

    @Deprecated
    public void visitMethodInsn(int i2, String str, String str2, String str3) {
        visitMethodInsn(i2 | (this.api < 327680 ? 256 : 0), str, str2, str3, i2 == 185);
    }

    public void visitMethodInsn(int i2, String str, String str2, String str3, boolean z) {
        if (this.api < 327680 && (i2 & 256) == 0) {
            if (z != (i2 == 185)) {
                throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
            }
            visitMethodInsn(i2, str, str2, str3);
        } else {
            MethodVisitor methodVisitor = this.f25122mv;
            if (methodVisitor != null) {
                methodVisitor.visitMethodInsn(i2 & (-257), str, str2, str3, z);
            }
        }
    }

    public void visitInvokeDynamicInsn(String str, String str2, Handle handle, Object... objArr) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitInvokeDynamicInsn(str, str2, handle, objArr);
        }
    }

    public void visitJumpInsn(int i2, Label label) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitJumpInsn(i2, label);
        }
    }

    public void visitLabel(Label label) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitLabel(label);
        }
    }

    public void visitLdcInsn(Object obj) {
        if (this.api < 327680 && ((obj instanceof Handle) || ((obj instanceof Type) && ((Type) obj).getSort() == 11))) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        if (this.api < 458752 && (obj instanceof ConstantDynamic)) {
            throw new UnsupportedOperationException("This feature requires ASM7");
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitLdcInsn(obj);
        }
    }

    public void visitIincInsn(int i2, int i3) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitIincInsn(i2, i3);
        }
    }

    public void visitTableSwitchInsn(int i2, int i3, Label label, Label... labelArr) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitTableSwitchInsn(i2, i3, label, labelArr);
        }
    }

    public void visitLookupSwitchInsn(Label label, int[] iArr, Label[] labelArr) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitLookupSwitchInsn(label, iArr, labelArr);
        }
    }

    public void visitMultiANewArrayInsn(String str, int i2) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitMultiANewArrayInsn(str, i2);
        }
    }

    public AnnotationVisitor visitInsnAnnotation(int i2, TypePath typePath, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitInsnAnnotation(i2, typePath, str, z);
        }
        return null;
    }

    public void visitTryCatchBlock(Label label, Label label2, Label label3, String str) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitTryCatchBlock(label, label2, label3, str);
        }
    }

    public AnnotationVisitor visitTryCatchAnnotation(int i2, TypePath typePath, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitTryCatchAnnotation(i2, typePath, str, z);
        }
        return null;
    }

    public void visitLocalVariable(String str, String str2, String str3, Label label, Label label2, int i2) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitLocalVariable(str, str2, str3, label, label2, i2);
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int i2, TypePath typePath, Label[] labelArr, Label[] labelArr2, int[] iArr, String str, boolean z) {
        if (this.api < 327680) {
            throw new UnsupportedOperationException(REQUIRES_ASM5);
        }
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            return methodVisitor.visitLocalVariableAnnotation(i2, typePath, labelArr, labelArr2, iArr, str, z);
        }
        return null;
    }

    public void visitLineNumber(int i2, Label label) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitLineNumber(i2, label);
        }
    }

    public void visitMaxs(int i2, int i3) {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitMaxs(i2, i3);
        }
    }

    public void visitEnd() {
        MethodVisitor methodVisitor = this.f25122mv;
        if (methodVisitor != null) {
            methodVisitor.visitEnd();
        }
    }
}
