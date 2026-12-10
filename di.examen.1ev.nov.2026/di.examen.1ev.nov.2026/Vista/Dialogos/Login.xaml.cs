using MahApps.Metro.Controls;
using MahApps.Metro.Controls.Dialogs;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;

namespace di.examen._1ev.nov._2026.Vista.Dialogos
{
    /// <summary>
    /// Lógica de interacción para Login.xaml
    /// </summary>
    public partial class Login : MetroWindow
    {
        private readonly Func<MainWindow> _mainWindowFactory;
        public Login(Func<MainWindow> mainWindowFactory)
        {
            InitializeComponent();
            _mainWindowFactory = mainWindowFactory;
        }



        private void btnLogin_Click(object sender, RoutedEventArgs e)
        {
            if (string.IsNullOrEmpty(txtcorreo.Text) || string.IsNullOrEmpty(passClaveAcceso.Password))
            {
                this.ShowMessageAsync("Error de inicio de sesión",
                    "Por favor, ingrese un nombre de usuario y una contraseña validos.");
            }
            else
            {
                if (string.Equals(txtcorreo.Text, "admin") || string.Equals(passClaveAcceso.Password, "admin"))
                {
                    MainWindow mainWindow = _mainWindowFactory();
                    Application.Current.MainWindow = mainWindow;
                    mainWindow.Show();
                    Close();
                }
                else {
                    this.ShowMessageAsync("Error de inicio de sesión",
                    "Por favor, ingrese un nombre de usuario y una contraseña validos.");
                }
            }
        }
    }
}
