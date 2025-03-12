#include <jni.h>
#include <string>
#include <cstdlib>
#include <vector>

std::vector<void*>MemoryVector;

extern "C" JNIEXPORT jstring JNICALL
Java_com_memorycleaner_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());
}
extern "C"
JNIEXPORT void JNICALL
Java_com_memorycleaner_MainActivity_JNIMemoryCleaner(JNIEnv *env, jobject thiz,
                                                     jlong total_memory) {
    // TODO: implement JNIMemoryCleaner()
    void *Memory= malloc(1024*1024*1024);
    for (int i = 0; i <=1+total_memory/(1024*1024)&&Memory ; ++i) {
        memset(Memory,0xFF,1024*1024*1024);
        MemoryVector.push_back(Memory);
        Memory= malloc(1024*1024*1024);
    }
    free(Memory);
    for (auto Memory:MemoryVector) {
        free(Memory);
    }
    MemoryVector.clear();
}