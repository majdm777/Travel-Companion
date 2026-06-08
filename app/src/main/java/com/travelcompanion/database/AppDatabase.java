package com.travelcompanion.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.travelcompanion.database.dao.JournalEntryDao;
import com.travelcompanion.database.dao.PackingItemDao;
import com.travelcompanion.database.dao.TripDao;
import com.travelcompanion.database.entities.JournalEntry;
import com.travelcompanion.database.entities.PackingItem;
import com.travelcompanion.database.entities.Trip;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Database(
    entities = {
        Trip.class,
        PackingItem.class,
        JournalEntry.class
    },
    version = 1,
    exportSchema = true
)
public abstract class AppDatabase extends RoomDatabase {
    

    private static final String DATABASE_NAME = "travel_companion_db";
    
    private static volatile AppDatabase INSTANCE;
    

    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);
    

    public abstract TripDao tripDao();
    

    public abstract PackingItemDao packingItemDao();
    

    public abstract JournalEntryDao journalEntryDao();
    
    // ==================== SINGLETON PATTERN ====================
    

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME
                    )
                    // Add callback for database creation
                    .addCallback(sRoomDatabaseCallback)
                    // Add migrations here when updating schema
                    // .addMigrations(MIGRATION_1_2)
                    // Allow queries on main thread (not recommended for production)
                    // .allowMainThreadQueries()
                    // Fallback to destructive migration if no migration path
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
    

    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            
            databaseWriteExecutor.execute(() -> {
                TripDao tripDao = INSTANCE.tripDao();
                PackingItemDao packingItemDao = INSTANCE.packingItemDao();
                JournalEntryDao journalEntryDao = INSTANCE.journalEntryDao();
                
                populateSampleData(tripDao, packingItemDao, journalEntryDao);
            });
        }
        
        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db) {
            super.onOpen(db);
        }
    };
    

    private static void populateSampleData(
            TripDao tripDao,
            PackingItemDao packingItemDao,
            JournalEntryDao journalEntryDao) {
        
        // Get current time for date calculations
        long now = System.currentTimeMillis();
        long dayInMillis = 24 * 60 * 60 * 1000L;
        

        Trip parisTrip = new Trip();
        parisTrip.setDestination("Paris, France");
        parisTrip.setStartDate(now + (30 * dayInMillis)); // 30 days from now
        parisTrip.setEndDate(now + (37 * dayInMillis));   // 7 day trip
        parisTrip.setBudget(3500.00);
        parisTrip.setSpent(500.00); // Deposits paid
        parisTrip.setTripType("leisure");
        parisTrip.setTransportation("Flight");
        parisTrip.setAccommodation("Hotel");
        parisTrip.setNotes("Visit Eiffel Tower, Louvre Museum, and try authentic French cuisine!");
        parisTrip.setNeedsWifi(true);
        parisTrip.setBreakfastIncluded(true);
        parisTrip.setStatus("upcoming");
        long parisId = tripDao.insert(parisTrip);
        
        packingItemDao.insert(new PackingItem(parisId, "Passport", "Documents"));
        packingItemDao.insert(new PackingItem(parisId, "Travel Insurance", "Documents"));
        packingItemDao.insert(new PackingItem(parisId, "Euro Currency", "Documents"));
        packingItemDao.insert(new PackingItem(parisId, "Comfortable Walking Shoes", "Clothing"));
        packingItemDao.insert(new PackingItem(parisId, "Light Jacket", "Clothing"));
        packingItemDao.insert(new PackingItem(parisId, "Phone Charger", "Electronics"));
        packingItemDao.insert(new PackingItem(parisId, "Camera", "Electronics"));
        packingItemDao.insert(new PackingItem(parisId, "Toothbrush", "Toiletries"));
        
        Trip tokyoTrip = new Trip();
        tokyoTrip.setDestination("Tokyo, Japan");
        tokyoTrip.setStartDate(now + (60 * dayInMillis)); // 60 days from now
        tokyoTrip.setEndDate(now + (74 * dayInMillis));   // 14 day trip
        tokyoTrip.setBudget(5000.00);
        tokyoTrip.setTripType("adventure");
        tokyoTrip.setTransportation("Flight");
        tokyoTrip.setAccommodation("Airbnb");
        tokyoTrip.setNotes("Experience Japanese culture, visit temples, and explore the city!");
        tokyoTrip.setNeedsWifi(true);
        tokyoTrip.setStatus("upcoming");
        long tokyoId = tripDao.insert(tokyoTrip);
        
        packingItemDao.insert(new PackingItem(tokyoId, "Passport", "Documents"));
        packingItemDao.insert(new PackingItem(tokyoId, "JR Rail Pass", "Documents"));
        packingItemDao.insert(new PackingItem(tokyoId, "Power Adapter", "Electronics"));
        packingItemDao.insert(new PackingItem(tokyoId, "Portable WiFi", "Electronics"));
        
        Trip nyTrip = new Trip();
        nyTrip.setDestination("New York, USA");
        nyTrip.setStartDate(now - (14 * dayInMillis)); // 14 days ago
        nyTrip.setEndDate(now - (7 * dayInMillis));    // Ended 7 days ago
        nyTrip.setBudget(2500.00);
        nyTrip.setSpent(2350.00);
        nyTrip.setTripType("leisure");
        nyTrip.setTransportation("Flight");
        nyTrip.setAccommodation("Hotel");
        nyTrip.setNotes("Amazing trip! Saw Broadway shows and visited Central Park.");
        nyTrip.setStatus("completed");
        long nyId = tripDao.insert(nyTrip);
        
        JournalEntry nyEntry1 = new JournalEntry(nyId, "Times Square at Night",
            "The lights of Times Square are incredible! So many people and so much energy.");
        nyEntry1.setLocation("Times Square, Manhattan");
        nyEntry1.setMood(5);
        nyEntry1.setEntryDate(now - (13 * dayInMillis));
        journalEntryDao.insert(nyEntry1);
        
        JournalEntry nyEntry2 = new JournalEntry(nyId, "Central Park Walk",
            "Spent the afternoon walking through Central Park. The fall colors are beautiful.");
        nyEntry2.setLocation("Central Park");
        nyEntry2.setMood(4);
        nyEntry2.setEntryDate(now - (11 * dayInMillis));
        journalEntryDao.insert(nyEntry2);
    }

    public void clearAllData() {
        databaseWriteExecutor.execute(() -> {
            // Clear in order due to foreign key constraints
            journalEntryDao().deleteAll();
            packingItemDao().deleteAll();
            tripDao().deleteAll();
        });
    }
    

    public static void destroyInstance() {
        if (INSTANCE != null && INSTANCE.isOpen()) {
            INSTANCE.close();
        }
        INSTANCE = null;
    }
}
