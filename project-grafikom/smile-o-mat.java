import gab.opencv .*;
import processing.video .*;
import java.awt .*;
Capture video;
OpenCV opencvWajah;
OpenCV opencvMulut;
OpenCV opencvMata;
String currentExpression = "NEUTRAL":
String lockedExpression = "NEUTRAL";
int holdTimer = 0;
boolean faceDetected = false;
void setup() {
size(800, 600, P3D);
pixelDensity(1);
surface.setTitle("Smile-O-Mat 3D - Multi-Expression Detector");
video = new Capture(this, 320, 240);
opencvWajah = new OpenCV(this, 320, 240);
opencvWajah.loadCascade(OpenCV.CASCADE_FRONTALFACE);
opencvMulut = new OpenCV(this, 320, 240);
opencvMulut.loadCascade(OpenCV.CASCADE_MOUTH);
opencvMata = new OpenCV(this, 320, 240);
opencvMata.loadCascade(OpenCV.CASCADE_EYE);
video.start();
void draw() {
if (video.available()) {
video.read();