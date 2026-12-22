package defpackage;

import android.R;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.lifecycle.Lifecycle$State;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends d1 {
    public final /* synthetic */ v3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(v3 v3Var) {
        super(1);
        this.f = v3Var;
    }

    @Override // defpackage.d1
    public final void s(int i, e1 e1Var, String str, Bundle bundle) {
        this.f.e(i, e1Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:266:0x057c  */
    /* JADX WARN: Code duplicated, block: B:349:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:350:0x06de  */
    /* JADX WARN: Code duplicated, block: B:352:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:355:0x06f5 A[LOOP:9: B:351:0x06e6->B:355:0x06f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:358:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:360:0x0703  */
    /* JADX WARN: Code duplicated, block: B:362:0x070d  */
    /* JADX WARN: Code duplicated, block: B:364:0x0715  */
    /* JADX WARN: Code duplicated, block: B:437:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:465:0x092c  */
    /* JADX WARN: Code duplicated, block: B:500:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:560:0x0b2b  */
    /* JADX WARN: Code duplicated, block: B:616:0x06fb A[EDGE_INSN: B:616:0x06fb->B:357:0x06fb BREAK  A[LOOP:9: B:351:0x06e6->B:355:0x06f5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x06fa A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v82, types: [qr] */
    /* JADX WARN: Type inference failed for: r2v83, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v84, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.util.ArrayList] */
    @Override // defpackage.d1
    public final e1 t(int i) {
        e1 e1Var;
        AccessibilityNodeInfo accessibilityNodeInfo;
        b21 b21Var;
        LinkedHashMap linkedHashMap;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        e1 e1Var2;
        int i2;
        AndroidViewHolder androidViewHolderB0;
        boolean z;
        boolean z2;
        int i3;
        i1 i1Var;
        l80 l80VarS;
        x11 x11VarO;
        boolean zP;
        Object obj;
        boolean z3;
        boolean zBooleanValue;
        ?? arrayList;
        ?? arrayList2;
        p7 p7Var;
        int i4;
        tb0 tb0VarA;
        e1 e1Var3 = null;
        boolean z4 = true;
        v3 v3Var = this.f;
        AndroidComposeView androidComposeView = v3Var.d;
        w2 viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (((viewTreeOwners == null || (tb0VarA = viewTreeOwners.a.a()) == null) ? null : tb0VarA.c) == Lifecycle$State.d) {
            i2 = i;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            e1 e1Var4 = new e1(accessibilityNodeInfoObtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = e1Var4.a;
            d21 d21Var = (d21) v3Var.o().e(i);
            if (d21Var == null) {
                i2 = i;
            } else {
                b21 b21Var2 = d21Var.a;
                if (i == -1) {
                    Object parentForAccessibility = androidComposeView.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    e1Var4.b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    b21 b21VarJ = b21Var2.j();
                    Integer numValueOf = b21VarJ != null ? Integer.valueOf(b21VarJ.g) : null;
                    if (numValueOf == null) {
                        g60.a0("semanticsNode " + i + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == androidComposeView.getSemanticsOwner().a().g) {
                        iIntValue = -1;
                    }
                    e1Var4.b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(androidComposeView, iIntValue);
                }
                e1Var4.c = i;
                accessibilityNodeInfoObtain.setSource(androidComposeView, i);
                accessibilityNodeInfoObtain.setBoundsInScreen(v3Var.f(d21Var));
                e1Var4.f("android.view.View");
                if (b21Var2.d.d.containsKey(f21.v)) {
                    e1Var4.f("android.widget.EditText");
                }
                i21 i21Var = f21.s;
                x11 x11Var = b21Var2.d;
                LinkedHashMap linkedHashMap2 = x11Var.d;
                if (linkedHashMap2.containsKey(i21Var)) {
                    e1Var4.f("android.widget.TextView");
                }
                Object obj2 = linkedHashMap2.get(f21.q);
                if (obj2 == null) {
                    obj2 = null;
                }
                if (((hy0) obj2) != null && (b21Var2.e || b21.h(b21Var2, true, 4).isEmpty())) {
                    if (hy0.a(2)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView.getContext().getResources().getString(2131296950));
                    } else {
                        e1Var4.f(null);
                    }
                }
                accessibilityNodeInfoObtain.setPackageName(androidComposeView.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(wi0.L(b21Var2));
                List listH = b21.h(b21Var2, true, 4);
                int size = listH.size();
                int i5 = 0;
                while (i5 < size) {
                    b21 b21Var3 = (b21) listH.get(i5);
                    if (v3Var.o().b(b21Var3.g)) {
                        AndroidViewHolder androidViewHolder = androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(b21Var3.c);
                        int i6 = b21Var3.g;
                        if (i6 != -1) {
                            if (androidViewHolder != null) {
                                accessibilityNodeInfoObtain.addChild(androidViewHolder);
                            } else {
                                accessibilityNodeInfoObtain.addChild(androidComposeView, i6);
                            }
                        }
                    }
                    i5++;
                    z4 = true;
                }
                boolean z5 = z4;
                if (i == v3Var.n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(z5);
                    e1Var4.a(y0.d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    e1Var4.a(y0.c);
                }
                k7 k7VarR = v3.r(b21Var2);
                if (k7VarR != null) {
                    androidComposeView.getFontFamilyResolver();
                    rn density = androidComposeView.getDensity();
                    String str = k7VarR.a;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list = k7VarR.b;
                    if (list != null) {
                        int size2 = list.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = size2;
                            j7 j7Var = (j7) list.get(i7);
                            List list2 = list;
                            x61 x61Var = (x61) j7Var.a;
                            e1 e1Var5 = e1Var4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long jC = x61Var.a.c();
                            cb1 ehVar = x61Var.a;
                            b21 b21Var4 = b21Var2;
                            LinkedHashMap linkedHashMap3 = linkedHashMap2;
                            if (!sg.c(jC, ehVar.c())) {
                                ehVar = jC != 16 ? new eh(jC) : d2.N;
                            }
                            long jC2 = ehVar.c();
                            int i9 = j7Var.b;
                            int i10 = j7Var.c;
                            vn0.u(spannableString2, jC2, i9, i10);
                            vn0.v(spannableString2, x61Var.b, density, i9, i10);
                            vw vwVar = x61Var.c;
                            tw twVar = x61Var.d;
                            if (vwVar == null && twVar == null) {
                                i4 = 33;
                            } else {
                                if (vwVar == null) {
                                    vwVar = vw.f;
                                }
                                StyleSpan styleSpan = new StyleSpan(vi1.t(vwVar, twVar != null ? twVar.a : 0));
                                i4 = 33;
                                spannableString2.setSpan(styleSpan, i9, i10, 33);
                            }
                            ya1 ya1Var = x61Var.m;
                            if (ya1Var != null) {
                                int i11 = ya1Var.a;
                                if ((i11 | 1) == i11) {
                                    spannableString2.setSpan(new UnderlineSpan(), i9, i10, i4);
                                }
                                if ((i11 | 2) == i11) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i9, i10, i4);
                                }
                            }
                            db1 db1Var = x61Var.j;
                            if (db1Var != null) {
                                spannableString2.setSpan(new ScaleXSpan(db1Var.a), i9, i10, i4);
                            }
                            xd0 xd0Var = x61Var.k;
                            if (xd0Var != null) {
                                spannableString2.setSpan(yd0.a.a(xd0Var), i9, i10, i4);
                            }
                            long j = x61Var.l;
                            if (j != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(wi0.d0(j)), i9, i10, i4);
                            }
                            i7++;
                            size2 = i8;
                            list = list2;
                            e1Var4 = e1Var5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            b21Var2 = b21Var4;
                            linkedHashMap2 = linkedHashMap3;
                        }
                    }
                    e1Var = e1Var4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    b21Var = b21Var2;
                    linkedHashMap = linkedHashMap2;
                    int length = str.length();
                    ?? arrayList3 = qr.d;
                    List list3 = k7VarR.d;
                    if (list3 != null) {
                        arrayList = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            Object obj3 = list3.get(i12);
                            j7 j7Var2 = (j7) obj3;
                            if ((j7Var2.a instanceof hf1) && l7.b(0, length, j7Var2.b, j7Var2.c)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = arrayList3;
                    }
                    int size4 = arrayList.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        j7 j7Var3 = (j7) arrayList.get(i13);
                        hf1 hf1Var = (hf1) j7Var3.a;
                        if (!(hf1Var instanceof hf1)) {
                            throw new ei();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(hf1Var.a).build(), j7Var3.b, j7Var3.c, 33);
                    }
                    int length2 = str.length();
                    if (list3 != null) {
                        arrayList2 = new ArrayList(list3.size());
                        int size5 = list3.size();
                        for (int i14 = 0; i14 < size5; i14++) {
                            Object obj4 = list3.get(i14);
                            j7 j7Var4 = (j7) obj4;
                            if ((j7Var4.a instanceof te1) && l7.b(0, length2, j7Var4.b, j7Var4.c)) {
                                arrayList2.add(obj4);
                            }
                        }
                    } else {
                        arrayList2 = arrayList3;
                    }
                    int size6 = arrayList2.size();
                    int i15 = 0;
                    while (true) {
                        p7Var = v3Var.G;
                        if (i15 >= size6) {
                            break;
                        }
                        j7 j7Var5 = (j7) arrayList2.get(i15);
                        te1 te1Var = (te1) j7Var5.a;
                        WeakHashMap weakHashMap = (WeakHashMap) p7Var.a;
                        Object uRLSpan = weakHashMap.get(te1Var);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(te1Var.a);
                            weakHashMap.put(te1Var, uRLSpan);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan, j7Var5.b, j7Var5.c, 33);
                        i15++;
                    }
                    int length3 = str.length();
                    if (list3 != null) {
                        arrayList3 = new ArrayList(list3.size());
                        int size7 = list3.size();
                        for (int i16 = 0; i16 < size7; i16++) {
                            Object obj5 = list3.get(i16);
                            j7 j7Var6 = (j7) obj5;
                            if ((j7Var6.a instanceof ec0) && l7.b(0, length3, j7Var6.b, j7Var6.c)) {
                                arrayList3.add(obj5);
                            }
                        }
                    }
                    int size8 = arrayList3.size();
                    for (int i17 = 0; i17 < size8; i17++) {
                        j7 j7Var7 = (j7) arrayList3.get(i17);
                        int i18 = j7Var7.b;
                        int i19 = j7Var7.c;
                        if (i18 != i19) {
                            Object obj6 = j7Var7.a;
                            ec0 ec0Var = (ec0) obj6;
                            if (ec0Var instanceof dc0) {
                                ec0Var.getClass();
                                g60.t(obj6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                dc0 dc0Var = (dc0) obj6;
                                j7 j7Var8 = new j7(i18, i19, dc0Var);
                                WeakHashMap weakHashMap2 = (WeakHashMap) p7Var.b;
                                Object uRLSpan2 = weakHashMap2.get(j7Var8);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(dc0Var.a);
                                    weakHashMap2.put(j7Var8, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i18, i19, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) p7Var.c;
                                Object bjVar = weakHashMap3.get(j7Var7);
                                if (bjVar == null) {
                                    bjVar = new bj(ec0Var);
                                    weakHashMap3.put(j7Var7, bjVar);
                                }
                                spannableString2.setSpan((ClickableSpan) bjVar, i18, i19, 33);
                            }
                        }
                    }
                    spannableString = (SpannableString) v3.L(spannableString2);
                } else {
                    e1Var = e1Var4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    b21Var = b21Var2;
                    linkedHashMap = linkedHashMap2;
                    spannableString = null;
                }
                accessibilityNodeInfoObtain.setText(spannableString);
                i21 i21Var2 = f21.A;
                LinkedHashMap linkedHashMap4 = linkedHashMap;
                if (linkedHashMap4.containsKey(i21Var2)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj7 = linkedHashMap4.get(i21Var2);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj7);
                }
                b21 b21Var5 = b21Var;
                String strQ = v3Var.q(b21Var5);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    z0.c(accessibilityNodeInfo2, strQ);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strQ);
                }
                accessibilityNodeInfoObtain.setCheckable(v3.p(b21Var5));
                Object obj8 = linkedHashMap4.get(f21.y);
                if (obj8 == null) {
                    obj8 = null;
                }
                ToggleableState toggleableState = (ToggleableState) obj8;
                if (toggleableState != null) {
                    if (toggleableState == ToggleableState.d) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (toggleableState == ToggleableState.e) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj9 = linkedHashMap4.get(f21.x);
                if (obj9 == null) {
                    obj9 = null;
                }
                Boolean bool = (Boolean) obj9;
                if (bool != null) {
                    accessibilityNodeInfo2.setChecked(bool.booleanValue());
                }
                if (!x11Var.e || b21.h(b21Var5, true, 4).isEmpty()) {
                    Object obj10 = linkedHashMap4.get(f21.a);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    List list4 = (List) obj10;
                    accessibilityNodeInfoObtain.setContentDescription(list4 != null ? (String) lg.j0(list4) : null);
                }
                Object obj11 = linkedHashMap4.get(f21.r);
                if (obj11 == null) {
                    obj11 = null;
                }
                String str2 = (String) obj11;
                if (str2 != null) {
                    b21 b21VarJ2 = b21Var5;
                    while (true) {
                        if (b21VarJ2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        i21 i21Var3 = g21.a;
                        x11 x11Var2 = b21VarJ2.d;
                        if (x11Var2.d.containsKey(i21Var3)) {
                            zBooleanValue = ((Boolean) x11Var2.b(i21Var3)).booleanValue();
                            break;
                        }
                        b21VarJ2 = b21VarJ2.j();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                i21 i21Var4 = f21.a;
                Object obj12 = linkedHashMap4.get(f21.h);
                if (obj12 == null) {
                    obj12 = null;
                }
                if (((ie1) obj12) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPassword(linkedHashMap4.containsKey(f21.z));
                accessibilityNodeInfoObtain.setEditable(linkedHashMap4.containsKey(f21.C));
                Object obj13 = linkedHashMap4.get(f21.D);
                if (obj13 == null) {
                    obj13 = null;
                }
                Integer num = (Integer) obj13;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(g60.k(b21Var5));
                i21 i21Var5 = f21.k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap4.containsKey(i21Var5));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) x11Var.b(i21Var5)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                accessibilityNodeInfo2.setVisibleToUser(wi0.M(b21Var5));
                Object obj14 = linkedHashMap4.get(f21.j);
                if (obj14 == null) {
                    obj14 = null;
                }
                if (obj14 != null) {
                    throw new ClassCastException();
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj15 = linkedHashMap4.get(w11.b);
                if (obj15 == null) {
                    obj15 = null;
                }
                k0 k0Var = (k0) obj15;
                if (k0Var == null) {
                    e1Var2 = e1Var;
                } else {
                    Object obj16 = linkedHashMap4.get(f21.x);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    g60.p(obj16, Boolean.TRUE);
                    accessibilityNodeInfo2.setClickable(true);
                    if (g60.k(b21Var5) && accessibilityNodeInfoObtain.isClickable()) {
                        y0 y0Var = new y0(null, 16, k0Var.a, null);
                        e1Var2 = e1Var;
                        e1Var2.a(y0Var);
                    } else {
                        e1Var2 = e1Var;
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj17 = linkedHashMap4.get(w11.c);
                if (obj17 == null) {
                    obj17 = null;
                }
                k0 k0Var2 = (k0) obj17;
                if (k0Var2 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (g60.k(b21Var5)) {
                        e1Var2.a(new y0(null, 32, k0Var2.a, null));
                    }
                }
                Object obj18 = linkedHashMap4.get(w11.n);
                if (obj18 == null) {
                    obj18 = null;
                }
                k0 k0Var3 = (k0) obj18;
                if (k0Var3 != null) {
                    e1Var2.a(new y0(null, 16384, k0Var3.a, null));
                }
                if (g60.k(b21Var5)) {
                    Object obj19 = linkedHashMap4.get(w11.i);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    k0 k0Var4 = (k0) obj19;
                    if (k0Var4 != null) {
                        e1Var2.a(new y0(null, 2097152, k0Var4.a, null));
                    }
                    Object obj20 = linkedHashMap4.get(w11.m);
                    if (obj20 == null) {
                        obj20 = null;
                    }
                    k0 k0Var5 = (k0) obj20;
                    if (k0Var5 != null) {
                        e1Var2.a(new y0(null, R.id.accessibilityActionImeEnter, k0Var5.a, null));
                    }
                    Object obj21 = linkedHashMap4.get(w11.o);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    k0 k0Var6 = (k0) obj21;
                    if (k0Var6 != null) {
                        e1Var2.a(new y0(null, 65536, k0Var6.a, null));
                    }
                    Object obj22 = linkedHashMap4.get(w11.p);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    k0 k0Var7 = (k0) obj22;
                    if (k0Var7 != null && accessibilityNodeInfoObtain.isFocused()) {
                        ClipDescription primaryClipDescription = androidComposeView.getClipboardManager().a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            e1Var2.a(new y0(null, 32768, k0Var7.a, null));
                        }
                    }
                }
                String strS = v3.s(b21Var5);
                if (!(strS == null || strS.length() == 0)) {
                    accessibilityNodeInfo2.setTextSelection(v3Var.n(b21Var5), v3Var.m(b21Var5));
                    Object obj23 = x11Var.d.get(w11.h);
                    if (obj23 == null) {
                        obj23 = null;
                    }
                    k0 k0Var8 = (k0) obj23;
                    e1Var2.a(new y0(null, 131072, k0Var8 != null ? k0Var8.a : null, null));
                    accessibilityNodeInfo2.addAction(256);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    Object obj24 = x11Var.d.get(f21.a);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    List list5 = (List) obj24;
                    if (list5 == null || list5.isEmpty()) {
                        if (x11Var.d.containsKey(w11.a)) {
                            if (b21Var5.d.d.containsKey(f21.v)) {
                                Object obj25 = b21Var5.d.d.get(f21.k);
                                if (obj25 == null) {
                                    obj25 = null;
                                }
                                if (g60.p(obj25, Boolean.TRUE)) {
                                    i1Var = i1.j;
                                    l80VarS = b21Var5.c.s();
                                    while (true) {
                                        if (l80VarS != null) {
                                            l80VarS = null;
                                            break;
                                        }
                                        if (((Boolean) i1Var.g(l80VarS)).booleanValue()) {
                                            break;
                                        }
                                        l80VarS = l80VarS.s();
                                    }
                                    if (l80VarS != null) {
                                        x11VarO = l80VarS.o();
                                        if (x11VarO != null) {
                                            obj = x11VarO.d.get(f21.k);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            zP = g60.p(obj, Boolean.TRUE);
                                        } else {
                                            zP = false;
                                        }
                                        z3 = zP ? false : true;
                                    }
                                }
                            } else {
                                i1Var = i1.j;
                                l80VarS = b21Var5.c.s();
                                while (true) {
                                    if (l80VarS != null) {
                                        l80VarS = null;
                                        break;
                                    }
                                    if (((Boolean) i1Var.g(l80VarS)).booleanValue()) {
                                        break;
                                        break;
                                    }
                                    l80VarS = l80VarS.s();
                                }
                                if (l80VarS != null) {
                                    x11VarO = l80VarS.o();
                                    if (x11VarO != null) {
                                        obj = x11VarO.d.get(f21.k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zP = g60.p(obj, Boolean.TRUE);
                                    } else {
                                        zP = false;
                                    }
                                    if (zP) {
                                    }
                                }
                            }
                            if (!z3) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                int i20 = Build.VERSION.SDK_INT;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add("androidx.compose.ui.semantics.id");
                CharSequence charSequenceE = e1Var2.e();
                if (!(charSequenceE == null || charSequenceE.length() == 0)) {
                    if (x11Var.d.containsKey(w11.a)) {
                        arrayList4.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                }
                if (x11Var.d.containsKey(f21.r)) {
                    arrayList4.add("androidx.compose.ui.semantics.testTag");
                }
                accessibilityNodeInfo2.setAvailableExtraData(arrayList4);
                Object obj26 = x11Var.d.get(f21.c);
                if (obj26 == null) {
                    obj26 = null;
                }
                yu0 yu0Var = (yu0) obj26;
                if (yu0Var != null) {
                    i21 i21Var6 = w11.g;
                    if (x11Var.d.containsKey(i21Var6)) {
                        e1Var2.f("android.widget.SeekBar");
                    } else {
                        e1Var2.f("android.widget.ProgressBar");
                    }
                    yu0 yu0Var2 = yu0.d;
                    float f = yu0Var.a;
                    if (yu0Var != yu0Var2) {
                        hg hgVar = yu0Var.b;
                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new d1(0, AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(hgVar.a).floatValue(), Float.valueOf(hgVar.b).floatValue(), f)).e);
                    }
                    if (x11Var.a(i21Var6) && g60.k(b21Var5)) {
                        if (f < vn0.j(Float.valueOf(yu0Var.a().b).floatValue(), Float.valueOf(yu0Var.a().a).floatValue())) {
                            e1Var2.a(y0.e);
                        }
                        if (f > vn0.k(Float.valueOf(yu0Var.a().a).floatValue(), Float.valueOf(yu0Var.a().b).floatValue())) {
                            e1Var2.a(y0.f);
                        }
                    }
                }
                m3.a(e1Var2, b21Var5);
                yi0.F(e1Var2, b21Var5);
                Object obj27 = b21Var5.i().d.get(f21.g);
                if (obj27 == null) {
                    obj27 = null;
                }
                if (obj27 != null) {
                    throw new ClassCastException();
                }
                b21 b21VarJ3 = b21Var5.j();
                if (b21VarJ3 != null) {
                    Object obj28 = b21VarJ3.i().d.get(f21.e);
                    if (obj28 == null) {
                        obj28 = null;
                    }
                    if (obj28 != null) {
                        Object obj29 = b21VarJ3.i().d.get(f21.f);
                        if (obj29 == null) {
                            obj29 = null;
                        }
                        kg kgVar = (kg) obj29;
                        if (kgVar == null || (kgVar.a >= 0 && kgVar.b >= 0)) {
                            if (b21Var5.i().d.containsKey(f21.x)) {
                                ArrayList arrayList5 = new ArrayList();
                                List listH2 = b21.h(b21VarJ3, true, 4);
                                int size9 = listH2.size();
                                int i21 = 0;
                                int i22 = 0;
                                while (i21 < size9) {
                                    b21 b21Var6 = (b21) listH2.get(i21);
                                    if (b21Var6.i().d.containsKey(f21.x)) {
                                        arrayList5.add(b21Var6);
                                        if (b21Var6.c.t() < b21Var5.c.t()) {
                                            i3 = 1;
                                            i22++;
                                        } else {
                                            i3 = 1;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    i21 += i3;
                                }
                                if (!arrayList5.isEmpty()) {
                                    boolean zE = yi0.e(arrayList5);
                                    int i23 = zE ? 0 : i22;
                                    int i24 = zE ? i22 : 0;
                                    Object obj30 = b21Var5.i().d.get(f21.x);
                                    Object obj31 = obj30;
                                    if (obj30 == null) {
                                        obj31 = Boolean.FALSE;
                                    }
                                    accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i23, 1, i24, 1, false, ((Boolean) obj31).booleanValue()));
                                }
                            }
                        }
                    }
                }
                g01 g01Var = (g01) wk0.y(b21Var5.k(), f21.o);
                k0 k0Var9 = (k0) wk0.y(b21Var5.k(), w11.d);
                if (g01Var != null && k0Var9 != null) {
                    Object obj32 = b21Var5.i().d.get(f21.f);
                    if (obj32 == null) {
                        obj32 = null;
                    }
                    if (obj32 == null) {
                        Object obj33 = b21Var5.i().d.get(f21.e);
                        if (obj33 == null) {
                            obj33 = null;
                        }
                        if (obj33 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        e1Var2.f("android.widget.HorizontalScrollView");
                    }
                    if (((Number) g01Var.a().a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (g60.k(b21Var5)) {
                        if (v3.y(g01Var)) {
                            e1Var2.a(y0.e);
                            e1Var2.a(!g60.m(b21Var5) ? y0.j : y0.h);
                        }
                        if (v3.x(g01Var)) {
                            e1Var2.a(y0.f);
                            e1Var2.a(!g60.m(b21Var5) ? y0.h : y0.j);
                        }
                    }
                }
                g01 g01Var2 = (g01) wk0.y(b21Var5.k(), f21.p);
                if (g01Var2 != null && k0Var9 != null) {
                    Object obj34 = b21Var5.i().d.get(f21.f);
                    if (obj34 == null) {
                        obj34 = null;
                    }
                    if (obj34 == null) {
                        Object obj35 = b21Var5.i().d.get(f21.e);
                        if (obj35 == null) {
                            obj35 = null;
                        }
                        if (obj35 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    if (!z) {
                        e1Var2.f("android.widget.ScrollView");
                    }
                    if (((Number) g01Var2.a().a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (g60.k(b21Var5)) {
                        if (v3.y(g01Var2)) {
                            e1Var2.a(y0.e);
                            e1Var2.a(y0.i);
                        }
                        if (v3.x(g01Var2)) {
                            e1Var2.a(y0.f);
                            e1Var2.a(y0.g);
                        }
                    }
                }
                if (i20 >= 29) {
                    n3.a(e1Var2, b21Var5);
                }
                CharSequence charSequence = (CharSequence) wk0.y(b21Var5.k(), f21.d);
                if (i20 >= 28) {
                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (g60.k(b21Var5)) {
                    k0 k0Var10 = (k0) wk0.y(b21Var5.k(), w11.q);
                    if (k0Var10 != null) {
                        e1Var2.a(new y0(k0Var10.a, 262144));
                    }
                    k0 k0Var11 = (k0) wk0.y(b21Var5.k(), w11.r);
                    if (k0Var11 != null) {
                        e1Var2.a(new y0(k0Var11.a, 524288));
                    }
                    k0 k0Var12 = (k0) wk0.y(b21Var5.k(), w11.s);
                    if (k0Var12 != null) {
                        e1Var2.a(new y0(k0Var12.a, 1048576));
                    }
                    x11 x11VarK = b21Var5.k();
                    i21 i21Var7 = w11.u;
                    if (x11VarK.a(i21Var7)) {
                        List list6 = (List) b21Var5.k().b(i21Var7);
                        int size10 = list6.size();
                        ll0 ll0Var = v3.N;
                        if (size10 >= ll0Var.b) {
                            throw new IllegalStateException(z1.o(new StringBuilder("Can't have more than "), ll0Var.b, " custom actions for one widget"));
                        }
                        z61 z61Var = new z61();
                        ul0 ul0Var = co0.a;
                        ul0 ul0Var2 = new ul0();
                        z61 z61Var2 = v3Var.t;
                        i2 = i;
                        if (od1.v(z61Var2.f, i2, z61Var2.d) >= 0) {
                            ul0 ul0Var3 = (ul0) z61Var2.b(i2);
                            ll0 ll0Var2 = new ll0();
                            int[] iArr = ll0Var.a;
                            int i25 = 0;
                            for (int i26 = ll0Var.b; i25 < i26; i26 = i26) {
                                ll0Var2.a(iArr[i25]);
                                i25++;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            if (list6.size() > 0) {
                                z1.v(list6.get(0));
                                g60.s(ul0Var3);
                                throw null;
                            }
                            if (arrayList6.size() > 0) {
                                z1.v(arrayList6.get(0));
                                ll0Var2.b(0);
                                throw null;
                            }
                        } else if (list6.size() > 0) {
                            z1.v(list6.get(0));
                            ll0Var.b(0);
                            throw null;
                        }
                        v3Var.s.c(i2, z61Var);
                        z61Var2.c(i2, ul0Var2);
                    } else {
                        i2 = i;
                    }
                } else {
                    i2 = i;
                }
                boolean zU = v3Var.u(b21Var5);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo2.setScreenReaderFocusable(zU);
                } else {
                    Bundle extras2 = accessibilityNodeInfo2.getExtras();
                    if (extras2 != null) {
                        extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zU ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                int iE = v3Var.C.e(i2);
                if (iE != -1) {
                    AndroidViewHolder androidViewHolderB1 = wi0.b0(androidComposeView.getAndroidViewsHandler$ui_release(), iE);
                    if (androidViewHolderB1 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(androidViewHolderB1);
                    } else {
                        accessibilityNodeInfo2.setTraversalBefore(androidComposeView, iE);
                    }
                    v3Var.e(i2, e1Var2, v3Var.E, null);
                }
                int iE2 = v3Var.D.e(i2);
                if (iE2 != -1 && (androidViewHolderB0 = wi0.b0(androidComposeView.getAndroidViewsHandler$ui_release(), iE2)) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(androidViewHolderB0);
                    v3Var.e(i2, e1Var2, v3Var.F, null);
                }
                e1Var3 = e1Var2;
            }
        }
        if (v3Var.p && i2 == v3Var.n) {
            v3Var.o = e1Var3;
        }
        return e1Var3;
    }

    @Override // defpackage.d1
    public final e1 u() {
        return t(this.f.n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:132:0x01db  */
    /* JADX WARN: Code duplicated, block: B:230:0x0355  */
    /* JADX WARN: Code duplicated, block: B:232:0x0359  */
    /* JADX WARN: Code duplicated, block: B:233:0x035b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0360  */
    /* JADX WARN: Code duplicated, block: B:237:0x0362  */
    /* JADX WARN: Code duplicated, block: B:240:0x0368  */
    /* JADX WARN: Code duplicated, block: B:241:0x036a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0370  */
    /* JADX WARN: Code duplicated, block: B:245:0x0372  */
    /* JADX WARN: Code duplicated, block: B:248:0x0378  */
    /* JADX WARN: Code duplicated, block: B:249:0x037a  */
    /* JADX WARN: Code duplicated, block: B:252:0x0380  */
    /* JADX WARN: Code duplicated, block: B:253:0x0382  */
    /* JADX WARN: Code duplicated, block: B:260:0x038e  */
    /* JADX WARN: Code duplicated, block: B:267:0x039a  */
    /* JADX WARN: Code duplicated, block: B:270:0x039f  */
    /* JADX WARN: Code duplicated, block: B:272:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:275:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:278:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:283:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:285:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:288:0x03de  */
    /* JADX WARN: Code duplicated, block: B:291:0x0416  */
    /* JADX WARN: Code duplicated, block: B:299:0x0434  */
    /* JADX WARN: Code duplicated, block: B:302:0x043d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0444  */
    /* JADX WARN: Code duplicated, block: B:308:0x044c  */
    /* JADX WARN: Code duplicated, block: B:352:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:354:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:357:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:360:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:362:0x04f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:363:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:366:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:369:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:371:0x0507  */
    /* JADX WARN: Code duplicated, block: B:377:0x0528  */
    /* JADX WARN: Code duplicated, block: B:379:0x052c  */
    /* JADX WARN: Code duplicated, block: B:381:0x0534  */
    /* JADX WARN: Code duplicated, block: B:382:0x0536  */
    /* JADX WARN: Code duplicated, block: B:384:0x053a  */
    /* JADX WARN: Code duplicated, block: B:386:0x0540  */
    /* JADX WARN: Code duplicated, block: B:387:0x0542  */
    /* JADX WARN: Code duplicated, block: B:390:0x0547  */
    /* JADX WARN: Code duplicated, block: B:482:0x068f  */
    /* JADX WARN: Code duplicated, block: B:488:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:495:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:497:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:500:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:502:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:613:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x017f, code lost:
    
        r1 = null;
     */
    @Override // defpackage.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean x(int r19, int r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instruction units count: 2116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3.x(int, int, android.os.Bundle):boolean");
    }
}
