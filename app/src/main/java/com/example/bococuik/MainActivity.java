package com.example.bococuik;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    item_adapter adapter;
    ListView lv;
    ArrayList<item> dst;
    EditText edtSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtSearch = findViewById(R.id.edtSearch);
        lv = findViewById(R.id.lv);
        dst = new ArrayList<>();
        dst.add(new item(
                R.drawable.t9_dongcung_,
                "Đông cung",
                "Phỉ Ngã Tư Tồn",
                "Đế vương vô tình, xưa nay vốn luôn như vậy. Chỉ là chàng có những lúc động lòng. Hẳn là có chứ! Bởi nếu không khi nàng hỏi “Chàng đã bao giờ thật lòng thích ta chưa, dù chỉ một phút?”, chàng đã không phải bỏ ra ngoài."
        ));
        dst.add(new item(
                R.drawable.t3_52hz_,
                "52Hz - Nhị nguyệt trúc",
                "Phương Thảo (52Hz)",
                "Là một bộ truyện xoay quanh cuộc đời bi kịch và sự quay ngược thời gian của nhân vật chính."
        ));
        dst.add(new item(
                R.drawable.t2_trieudu_,
                "Triều du",
                "Mộc Qua Hoàng",
                "Hai học sinh cá biệt giả vờ yếu kém nhưng thực chất lại giỏi, cùng nhau trải qua các tình huống dở khóc dở cười và dần nảy sinh tình cảm."
        ));
        dst.add(new item(
                R.drawable.t4_mdts_,
                "Ma đạo tổ sư",
                "Mặc Hương Đồng Khứu",
                "Một thế giới giả tưởng, nơi con người tu luyện để trở nên bất tử, gọi là tiên."
        ));
        dst.add(new item(
                R.drawable.t5_vugia_,
                "Vu giả",
                "Thi Vũ",
                "Vu giả được dùng để hiến tế cho Ma thần, là người con trai thánh khiết giúp Ma thần tẩy rửa tội ác."
        ));
        dst.add(new item(
                R.drawable.t6_hua_,
                "Here U Are",
                "DJun",
                "Bộ truyện xoay quanh những hiểu lầm, tình huống khó xử và áp lực từ xã hội mà họ phải đối mặt."
        ));
        dst.add(new item(
                R.drawable.t7_dt_,
                "Đạo Tình",
                "Chu Ngọc",
                "Đạo Tình là thế giới của xã hội đen, của những cuộc phiêu lưu, những hành trình đầy hiểm nguy và kịch tính."
        ));
        dst.add(new item(
                R.drawable.t8_tyddd_,
                "Tình yêu đau dạ dày",
                "Điệp Chi Linh",
                "Yêu đơn phương là một loại tình yêu đau đớn, còn gì đau lòng hơn khi nhìn người mình yêu thương đi chăm sóc người khác còn mình đứng xếp hàng khổ sở như vậy."
        ));
        dst.add(new item(
                R.drawable.t1_dbct_,
                "Đôi bạn cùng tiến",
                "Đại Bông",
                "Sinh ra trong gia đình sung túc đủ đầy nhưng Nhật lại luôn cảm thấy bực bội và ghen tị với em trai vì nó lúc nào cũng được bố mẹ thiên vị. Cậu cố tin vào lời giải thích “làm anh thì phải nhường em” của bố mẹ, để rồi bàng hoàng nhận ra sự thực không hoàn toàn là như vậy."
        ));


        adapter = new item_adapter(this, R.layout.item, dst);
        lv.setAdapter(adapter);

        edtSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String key = edtSearch.getText().toString().trim();
                boolean timthay = false;

                if (key.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập tên truyện cần tìm", Toast.LENGTH_SHORT).show();
                    return;
                }

                for (item tr : dst) {
                    if (tr.getTen().equalsIgnoreCase(key)) {
                        ArrayList<item> ketQua = new ArrayList<>();
                        ketQua.add(tr);
                        lv.setAdapter(new item_adapter(MainActivity.this, R.layout.item, ketQua));
                        timthay = true;
                        break;
                    }
                }

                if (!timthay) {
                    ArrayList<String> thongBao = new ArrayList<>();
                    thongBao.add("Không có kết quả tìm kiếm");

                    // Dùng adapter chữ mặc định của Android
                    lv.setAdapter(new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, thongBao));
                }
            }
        });

    }
}
