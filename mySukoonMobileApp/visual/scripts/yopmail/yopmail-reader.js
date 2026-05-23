const yopmail = require('easy-yopmail');
 
const email =
    process.argv[2];
 
async function fetchOtp() {
 
    const maxRetries = 3;
 
    const retryInterval = 5000;
 
    for (let attempt = 1;
         attempt <= maxRetries;
         attempt++) {
 
        try {
 
            const mails =
                await yopmail.getInbox(email);
 
            const inbox =
                mails.inbox || [];
 
            if (inbox.length === 0) {
 
                throw new Error(
                    'No mails found');
            }
 
            const latestMail =
                inbox[0];
 
            const mail =
                await yopmail.readMessage(
 
                    email,
 
                    latestMail.id);
 
            //console.log(
                //JSON.stringify(mail, null, 2));
 
            const content =
                mail.content
                || mail.body
                || '';
 
            const regex =
                /\d{6}/;
 
            const match =
                content.match(regex);
 
            if (!match) {
 
                throw new Error(
                    'OTP not found');
            }
 
            console.log(match[0]);
 
            return;
 
        } catch (error) {
 
            console.log(error);
 
            if (attempt < maxRetries) {
 
                await new Promise(
 
                    resolve =>
 
                        setTimeout(
                            resolve,
                            retryInterval));
            }
        }
    }
 
    process.exit(1);
}
 
fetchOtp();