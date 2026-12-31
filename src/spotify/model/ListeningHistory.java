package spotify.model;

import java.util.ArrayList;
import java.util.List;

public class ListeningHistory {

    private List<ListeningRecord>  records=new ArrayList<>();


    public void addRecord(ListeningRecord record)
    { if (record==null) throw new IllegalArgumentException("Inregistrarea nu poate fi null.");
        records.add(record);
    }

   public List<ListeningRecord> getRecords()
   {
       return new ArrayList<>(records);
   }

   public int getListeningCount()
   {  int i=0;
       for (ListeningRecord record: records)
           i++;
       return i;
   }

}
