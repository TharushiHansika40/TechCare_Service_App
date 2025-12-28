package com.example.techcareservices.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.FAQ
import com.example.techcareservices.models.MaintenanceTip
import com.example.techcareservices.models.SupportContact

/**
 * Support Activity - FAQs, maintenance tips, and customer support contacts
 */
class SupportActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var tabContainer: View
    private lateinit var faqContainer: View
    private lateinit var tipsContainer: View
    private lateinit var contactsContainer: View
    private lateinit var faqListView: ListView
    private lateinit var tipsListView: ListView
    private lateinit var contactsListView: ListView
    private lateinit var searchView: SearchView
    private lateinit var tabButtons: List<View>

    private var allFAQs = listOf<FAQ>()
    private var allTips = listOf<MaintenanceTip>()
    private var allContacts = listOf<SupportContact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_support)

        dbHelper = DatabaseHelper(this)

        // Initialize views
        initializeViews()

        // Load data from database
        loadFAQs()
        loadMaintenanceTips()
        loadSupportContacts()

        // Setup tabs
        setupTabs()

        // Setup search
        setupSearch()

        supportActionBar?.title = "Support & Tips"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun initializeViews() {
        faqContainer = findViewById(R.id.faqContainer) ?: createContainer("faqContainer")
        tipsContainer = findViewById(R.id.tipsContainer) ?: createContainer("tipsContainer")
        contactsContainer = findViewById(R.id.contactsContainer) ?: createContainer("contactsContainer")
        
        faqListView = findViewById(R.id.faqListView) ?: ListView(this)
        tipsListView = findViewById(R.id.tipsListView) ?: ListView(this)
        contactsListView = findViewById(R.id.contactsListView) ?: ListView(this)
        
        // Try to get search view from menu, create fallback
        searchView = try {
            findViewById(R.id.searchView) ?: SearchView(this)
        } catch (e: Exception) {
            SearchView(this)
        }
    }

    private fun createContainer(id: String): View {
        val container = View(this)
        container.id = resources.getIdentifier(id, "id", packageName)
        return container
    }

    private fun setupTabs() {
        val faqTab = findViewById<View>(R.id.faqTab)
        val tipsTab = findViewById<View>(R.id.tipsTab)
        val contactTab = findViewById<View>(R.id.contactTab)

        tabButtons = listOf(faqTab ?: View(this), tipsTab ?: View(this), contactTab ?: View(this))

        faqTab?.setOnClickListener { showFAQTab() }
        tipsTab?.setOnClickListener { showTipsTab() }
        contactTab?.setOnClickListener { showContactsTab() }

        // Show FAQ tab by default
        showFAQTab()
    }

    private fun setupSearch() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filterData(newText ?: "")
                return true
            }
        })
    }

    private fun loadFAQs() {
        allFAQs = dbHelper.getAllFAQs()
        displayFAQs(allFAQs)
    }

    private fun loadMaintenanceTips() {
        allTips = dbHelper.getAllMaintenanceTips()
        displayMaintenanceTips(allTips)
    }

    private fun loadSupportContacts() {
        allContacts = dbHelper.getActiveSupportContacts()
        displaySupportContacts(allContacts)
    }

    private fun displayFAQs(faqs: List<FAQ>) {
        val faqList = mutableListOf<Map<String, String>>()
        for (faq in faqs) {
            faqList.add(
                mapOf(
                    "question" to faq.question,
                    "answer" to faq.answer,
                    "category" to faq.category
                )
            )
        }

        val adapter = SimpleAdapter(
            this,
            faqList,
            R.layout.item_faq,
            arrayOf("question", "answer"),
            intArrayOf(R.id.faqQuestion, R.id.faqAnswer)
        )
        faqListView.adapter = adapter

        faqListView.setOnItemClickListener { _, _, position, _ ->
            val selectedFAQ = faqs[position]
            showFAQDetail(selectedFAQ)
        }
    }

    private fun displayMaintenanceTips(tips: List<MaintenanceTip>) {
        val tipsList = mutableListOf<Map<String, String>>()
        for (tip in tips) {
            tipsList.add(
                mapOf(
                    "title" to tip.title,
                    "device" to tip.deviceType,
                    "description" to tip.description
                )
            )
        }

        val adapter = SimpleAdapter(
            this,
            tipsList,
            R.layout.item_tip,
            arrayOf("device", "title", "description"),
            intArrayOf(R.id.tipDevice, R.id.tipTitle, R.id.tipDescription)
        )
        tipsListView.adapter = adapter

        tipsListView.setOnItemClickListener { _, _, position, _ ->
            val selectedTip = tips[position]
            showTipDetail(selectedTip)
        }
    }

    private fun displaySupportContacts(contacts: List<SupportContact>) {
        val contactsList = mutableListOf<Map<String, String>>()
        for (contact in contacts) {
            contactsList.add(
                mapOf(
                    "label" to contact.label,
                    "type" to contact.contactType,
                    "value" to contact.value
                )
            )
        }

        val adapter = SimpleAdapter(
            this,
            contactsList,
            R.layout.item_support_contact,
            arrayOf("label", "value"),
            intArrayOf(R.id.contactLabel, R.id.contactValue)
        )
        contactsListView.adapter = adapter

        contactsListView.setOnItemClickListener { _, _, position, _ ->
            val selectedContact = contacts[position]
            handleContactClick(selectedContact)
        }
    }

    private fun showFAQDetail(faq: FAQ) {
        // In a production app, you would open a detail activity or dialog
        // For now, we'll create a simple alert
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(faq.question)
            .setMessage(faq.answer)
            .setPositiveButton("Close") { dialog, _ -> dialog.dismiss() }
            .create()
        dialog.show()
    }

    private fun showTipDetail(tip: MaintenanceTip) {
        val fullMessage = "${tip.description}\n\n${tip.tips}"
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(tip.title)
            .setMessage(fullMessage)
            .setPositiveButton("Close") { dialog, _ -> dialog.dismiss() }
            .create()
        dialog.show()
    }

    private fun handleContactClick(contact: SupportContact) {
        when (contact.contactType) {
            "phone" -> {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.value}"))
                startActivity(intent)
            }
            "email" -> {
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${contact.value}"))
                startActivity(intent)
            }
            "whatsapp" -> {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/${contact.value}"))
                startActivity(intent)
            }
            "chat" -> {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(contact.value))
                startActivity(intent)
            }
            "address" -> {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/?q=${Uri.encode(contact.value)}"))
                startActivity(intent)
            }
        }
    }

    private fun filterData(query: String) {
        if (query.isEmpty()) {
            displayFAQs(allFAQs)
            displayMaintenanceTips(allTips)
        } else {
            val filteredFAQs = allFAQs.filter {
                it.question.contains(query, ignoreCase = true) ||
                it.answer.contains(query, ignoreCase = true)
            }
            val filteredTips = allTips.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.deviceType.contains(query, ignoreCase = true) ||
                it.tips.contains(query, ignoreCase = true)
            }
            
            displayFAQs(filteredFAQs)
            displayMaintenanceTips(filteredTips)
        }
    }

    private fun showFAQTab() {
        faqContainer.visibility = View.VISIBLE
        tipsContainer.visibility = View.GONE
        contactsContainer.visibility = View.GONE
    }

    private fun showTipsTab() {
        faqContainer.visibility = View.GONE
        tipsContainer.visibility = View.VISIBLE
        contactsContainer.visibility = View.GONE
    }

    private fun showContactsTab() {
        faqContainer.visibility = View.GONE
        tipsContainer.visibility = View.GONE
        contactsContainer.visibility = View.VISIBLE
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

