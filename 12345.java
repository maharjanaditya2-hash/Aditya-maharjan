
class typingdemo{
public static void main (string[] args){
int a=10;
float number=a;
system.out.printIn(a);
system.out.printIn(number);
}
}





class typingdemo {
public static void main (string[] args){    
float number=10.5f
int a=(int)number;
system.out.printin.("before float value:"+number);
system.out.printin("after change in int value:"+a );
}
 }
  


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Form</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: linear-gradient(135deg, #667eea, #764ba2);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .container {
            background: white;
            width: 400px;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.2);
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        .input-box {
            margin-bottom: 15px;
        }

        .input-box label {
            display: block;
            margin-bottom: 6px;
            color: #333;
            font-weight: bold;
        }

        .input-box input,
        .input-box select {
            width: 100%;
            padding: 11px;
            border: 1px solid #ccc;
            border-radius: 6px;
            outline: none;
            font-size: 14px;
        }

        .input-box input:focus,
        .input-box select:focus {
            border-color: #667eea;
        }

        .gender {
            margin-bottom: 15px;
        }

        .gender label {
            margin-right: 12px;
        }

        .terms {
            margin-bottom: 18px;
            font-size: 14px;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #667eea;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background: #764ba2;
        }

        .login {
            text-align: center;
            margin-top: 18px;
            font-size: 14px;
        }

        .login a {
            color: #667eea;
            text-decoration: none;
        }
    </style>
</head>
<body>

    <div class="container">
        <h2>Registration Form</h2>

        <form action="#" method="post">

            <div class="input-box">
                <label>Full Name</label>
                <input type="text" placeholder="Enter your full name" required>
            </div>

            <div class="input-box">
                <label>Email Address</label>
                <input type="email" placeholder="Enter your email" required>
            </div>

            <div class="input-box">
                <label>Phone Number</label>
                <input type="tel" placeholder="Enter your phone number" required>
            </div>

            <div class="gender">
                <label><b>Gender:</b></label><br><br>
                <label>
                    <input type="radio" name="gender" value="Male" required> Male
                </label>
                <label>
                    <input type="radio" name="gender" value="Female"> Female
                </label>
                <label>
                    <input type="radio" name="gender" value="Other"> Other
                </label>
            </div>

            <div class="input-box">
                <label>Password</label>
                <input type="password" placeholder="Enter password" required minlength="8">
            </div>

            <div class="input-box">
                <label>Confirm Password</label>
                <input type="password" placeholder="Confirm password" required minlength="8">
            </div>

            <div class="terms">
                <input type="checkbox" required>
                I agree to the Terms and Conditions.
            </div>

            <button type="submit">Register Now</button>

            <div class="login">
                Already have an account?
                <a href="#">Login Here</a>
            </div>

        </form>
    </div>

</body>
</html>
