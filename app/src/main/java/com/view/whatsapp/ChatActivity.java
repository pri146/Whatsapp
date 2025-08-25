package com.view.whatsapp;

public class ChatActivity extends AppCompatActivity {

    EditText etMessage;
    Button btnSend;
    RecyclerView recyclerView;

    String receiverId, senderId;
    DatabaseReference chatsRef;

    List<Message> messageList = new ArrayList<>();
    MessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        senderId = FirebaseAuth.getInstance().getUid();
        receiverId = getIntent().getStringExtra("receiver_id");

        chatsRef = FirebaseDatabase.getInstance().getReference("Chats");

        btnSend.setOnClickListener(v -> {
            String msg = etMessage.getText().toString();
            String msgId = chatsRef.push().getKey();
            Message message = new Message(msgId, senderId, receiverId, msg);

            chatsRef.child(msgId).setValue(message);
            etMessage.setText("");
        });

        chatsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messageList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Message message = data.getValue(Message.class);
                    if ((message.getSenderId().equals(senderId) && message.getReceiverId().equals(receiverId)) ||
                            (message.getSenderId().equals(receiverId) && message.getReceiverId().equals(senderId))) {
                        messageList.add(message);
                    }
                }
                adapter = new MessageAdapter(messageList, senderId);
                recyclerView.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}
