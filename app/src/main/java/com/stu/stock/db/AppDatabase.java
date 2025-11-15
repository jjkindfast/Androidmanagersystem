package com.stu.stock.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.stu.stock.dao.InboundDao;
import com.stu.stock.dao.InventoryDao;
import com.stu.stock.dao.InventoryRecordDao;
import com.stu.stock.dao.OutboundDao;
import com.stu.stock.dao.ProductDao;
import com.stu.stock.dao.UserDao;
import com.stu.stock.model.Inbound;
import com.stu.stock.model.Inventory;
import com.stu.stock.model.InventoryRecord;
import com.stu.stock.model.Outbound;
import com.stu.stock.model.Product;
import com.stu.stock.model.User;

@Database(
    entities = {User.class, Product.class, Inbound.class, Outbound.class, Inventory.class, InventoryRecord.class},
    version = 6,  // 增加版本号到6，强制重建数据库以移除stocktakes表
    exportSchema = false
)
@TypeConverters({DateConverter.class})
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract ProductDao productDao();
    public abstract InboundDao inboundDao();
    public abstract OutboundDao outboundDao();
    public abstract InventoryDao inventoryDao();
    public abstract InventoryRecordDao inventoryRecordDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "stock_database")
                            .fallbackToDestructiveMigration() // 添加这行以允许破坏性迁移
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}