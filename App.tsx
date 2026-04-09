import React, { useCallback, useState } from 'react';
import { StyleSheet, Text, TouchableOpacity, View } from 'react-native';
import { NavigationContainer } from '@react-navigation/native';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import SyncFrameView, {
  type OnSyncFrameEventData,
} from './src/specs/RNSyncFrameViewNativeComponent';

function SyncFrameScreen() {
  const [paddingBottom, setPaddingBottom] = useState(0);
  const [isReady, setIsReady] = useState(false);
  const [shouldFireEvent, setShouldFireEvent] = useState(false);

  const handleSyncFrame = useCallback(
    (event: { nativeEvent: OnSyncFrameEventData }) => {
      console.log('[JS] onSyncFrame received — value:', event.nativeEvent.value, 't=', Date.now(), 'ms');
      setPaddingBottom(event.nativeEvent.value);
      setIsReady(true);
      setShouldFireEvent(false);
      console.log('[JS] onSyncFrame — state setters called, t=', Date.now(), 'ms');
    },
    [],
  );

  return (
    <View style={styles.root}>
      <SyncFrameView
        style={[styles.syncFrame, { paddingBottom }]}
        onSyncFrame={handleSyncFrame}
        isJSPaddingApplied={isReady}
        shouldFireEvent={shouldFireEvent}
      >
        <View style={styles.footer} />
      </SyncFrameView>
      <TouchableOpacity
        style={styles.triggerButton}
        onPress={() => {
          console.log('[JS] button pressed — setting shouldFireEvent=true');
          setShouldFireEvent(true);
        }}
      >
        <Text style={styles.triggerButtonText}>Fire Sync Event</Text>
      </TouchableOpacity>
    </View>
  );
}

const Tab = createBottomTabNavigator();

export default function App() {
  return (
    <NavigationContainer>
      <Tab.Navigator
        screenOptions={{
          headerShown: false,
        }}
      >
        <Tab.Screen
          name="TabOne"
          component={SyncFrameScreen}
          options={{ tabBarLabel: 'Sync 1' }}
        />
        <Tab.Screen
          name="TabTwo"
          component={SyncFrameScreen}
          options={{ tabBarLabel: 'Sync 2' }}
        />
        <Tab.Screen
          name="TabThree"
          component={SyncFrameScreen}
          options={{ tabBarLabel: 'Sync 3' }}
        />
      </Tab.Navigator>
    </NavigationContainer>
  );
}

const styles = StyleSheet.create({
  root: {
    flex: 1,
  },
  syncFrame: {
    flex: 1,
    backgroundColor: 'gray',
    justifyContent: 'flex-end',
  },
  footer: {
    width: '100%',
    height: 60,
    backgroundColor: 'cyan',
  },
  triggerButton: {
    position: 'absolute',
    bottom: 80,
    alignSelf: 'center',
    backgroundColor: '#333',
    paddingHorizontal: 24,
    paddingVertical: 12,
    borderRadius: 8,
  },
  triggerButtonText: {
    color: '#fff',
    fontWeight: 'bold',
  },
});
