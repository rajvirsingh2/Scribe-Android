package local.clipcheck;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.util.Log;
import android.view.inputmethod.*;
public class Check extends Activity {
 public void onCreate(Bundle b){
 super.onCreate(b);
 EditText e=new EditText(this){
 public InputConnection onCreateInputConnection(EditorInfo info){
 return new InputConnectionWrapper(super.onCreateInputConnection(info),false){
 public CharSequence getTextBeforeCursor(int n,int flags){
 CharSequence s=super.getTextBeforeCursor(n,flags);
 Log.i("EditorBench","before request="+n+" returned="+(s==null?-1:s.length()));
 return s;
 }
 public SurroundingText getSurroundingText(int before,int after,int flags){
 SurroundingText t=super.getSurroundingText(before,after,flags);
 Log.i("EditorBench","bounded="+before+" returned="+t.getText().length()+" offset="+t.getOffset()+" selection="+t.getSelectionStart());
 return t;
 }
 public ExtractedText getExtractedText(ExtractedTextRequest r,int flags){
 ExtractedText t=super.getExtractedText(r,flags);
 Log.i("EditorBench","extract offset="+t.startOffset+" selection="+t.selectionStart+" returned="+(t==null?-1:t.text.length()));
 return t;
 }
 public boolean commitText(CharSequence s,int pos){
 Log.i("EditorBench","commit cursor="+((EditText)Check.this.findViewById(123)).getSelectionStart()+" length="+s.length());
 return super.commitText(s,pos);
 }
 };
 }
 };
 e.setId(123); e.setInputType(1);
 e.setSingleLine(false); e.setGravity(16);
 int size=getIntent().getIntExtra("size",100);
 e.setText("draft ".repeat(size/6)+"test");
 if(getIntent().getBooleanExtra("full",false)) e.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(e.length()+1)});
 e.setSelection(e.length());
 Log.i("EditorBench","draft="+e.length());
 setContentView(e);
 }}
