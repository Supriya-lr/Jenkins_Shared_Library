def call(String emailSubject, String emailBody, String recipients) {
    emailtext( 
        subject: emailSubject, 
        body: emailBody, 
        to: recipients,
        mimeType: 'text/html'
    ) 
    echo "Email sent to ${recipients} with subject: ${emailSubject}"
    }
}