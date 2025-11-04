package com.example.bococuik;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class item_adapter extends ArrayAdapter<item> {
    private Context context;
    private int layout;
    private ArrayList<item> dst;

    public item_adapter(Context context, int layout, ArrayList<item> dst) {
        super(context, layout, dst);
        this.context = context;
        this.layout = layout;
        this.dst = dst;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext()); //Tạo mới view
            convertView = inflater.inflate(R.layout.item, parent, false);
        }

        //Ánh xạ các thành phần vào giao diện
        ImageView img = convertView.findViewById(R.id.img);
        TextView tvten = convertView.findViewById(R.id.tvten);
        TextView tvtacgia = convertView.findViewById(R.id.tvtacgia);
        TextView tvmota = convertView.findViewById(R.id.tvmota);
        Button btn = convertView.findViewById(R.id.btn);
        item it = getItem(position);

        // Gán dữ liệu vào view
        if (it != null) {
            img.setImageResource(it.getAnh());
            tvten.setText(it.getTen());
            tvtacgia.setText(it.getTacgia());
            tvmota.setText(it.getMota());

            btn.setOnClickListener(v -> {
                Toast.makeText(getContext(), "Đọc: " + it.getTen(), Toast.LENGTH_SHORT).show();
            });
        }
        return convertView;
    }

}
