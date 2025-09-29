package valdez.francisco.digimind.ui.dashboard

import android.app.TimePickerDialog
import android.icu.util.Calendar
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import valdez.francisco.digimind.R
import valdez.francisco.digimind.databinding.FragmentDashboardBinding
import valdez.francisco.digimind.ui.Task
import valdez.francisco.digimind.ui.home.HomeFragment
import java.text.SimpleDateFormat

class DashboardFragment : Fragment() {

    private lateinit var dashboardViewModel: DashboardViewModel

    @RequiresApi(Build.VERSION_CODES.N)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)
        val root = inflater.inflate(R.layout.fragment_dashboard, container, false)

        val btn_time: Button = root.findViewById(R.id.btn_time)

        btn_time.setOnClickListener{
            val cal = Calendar.getInstance()
            val timeSetListener = TimePickerDialog.OnTimeSetListener{timePicker, hour, minute ->
                cal.set(Calendar.HOUR_OF_DAY, hour)
                cal.set(Calendar.MINUTE, minute)

                btn_time.text = SimpleDateFormat("HH:mm").format(cal.time)
            }
            TimePickerDialog(root.context, timeSetListener, cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                true).show()
        }

        val btn_save:Button  = root.findViewById(R.id.btn_save)
        val et_titulo:EditText  = root.findViewById(R.id.et_task)
        val checkMonday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkTuesday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkWednesday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkThursday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkFriday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkSaturday:CheckBox  = root.findViewById(R.id.checkMonday)
        val checkSunday:CheckBox  = root.findViewById(R.id.checkMonday)

        btn_save.setOnClickListener{
            var title = et_titulo.text.toString()
            var time = btn_time.text.toString()
            var days = ArrayList<String>()

            if(checkMonday.isChecked)
                days.add("Monday")
            if(checkTuesday.isChecked)
                days.add("Tuesday")
            if(checkWednesday.isChecked)
                days.add("Wednesday")
            if(checkThursday.isChecked)
                days.add("Function…")
            if(checkFriday.isChecked)
                days.add("Friday")
            if(checkSaturday.isChecked)
                days.add("Saturday")
            if(checkSunday.isChecked)
                days.add("Sunday")

            var task = Task(title, days, time)
            HomeFragment.tasks.add(task)

            Toast.makeText(root.context, "New task added", Toast.LENGTH_SHORT).show()
        }

        return root
    }
}